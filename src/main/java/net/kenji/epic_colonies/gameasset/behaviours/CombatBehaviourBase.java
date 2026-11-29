package net.kenji.epic_colonies.gameasset.behaviours;

import com.mojang.datafixers.util.Pair;
import net.kenji.epic_colonies.EpicColoniesConfigCommon;
import net.kenji.epic_colonies.api.interfaces.IDynamicBehaviorWeight;
import net.kenji.epic_colonies.gameasset.patch.base.AbstractExpressiveHumanoidPatch;
import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.world.capabilities.entitypatch.HumanoidMobPatch;
import yesman.epicfight.world.capabilities.entitypatch.MobPatch;
import yesman.epicfight.world.capabilities.item.Style;
import yesman.epicfight.world.capabilities.item.WeaponCategory;
import yesman.epicfight.world.entity.ai.goal.CombatBehaviors;

import java.util.ArrayList;
import java.util.List;
import java.util.function.ToDoubleFunction;

public abstract class CombatBehaviourBase {
    public static final List<CompatMobCombatBehaviours.WeaponMotionDetails> behaviourList = new ArrayList<>();

    public enum AttackWeightType{
        SINGLE_X4,
        SINGLE_X3,
        SINGLE_X2,
        SINGLE_X1,
        DOUBLE,
        TRIPLE,
        QUAD,
        X5,
    }
    public enum DodgeWeightType{
        RIGHT,
        LEFT,
        BACK
    }
    public static int getAttackWeight(AttackWeightType type){
        return switch (type){
            case SINGLE_X4 -> EpicColoniesConfigCommon.SINGLE_ATTACK_WEIGHT_X4.get();
            case SINGLE_X3 -> EpicColoniesConfigCommon.SINGLE_ATTACK_WEIGHT_X3.get();
            case SINGLE_X2 -> EpicColoniesConfigCommon.SINGLE_ATTACK_WEIGHT_X2.get();
            case SINGLE_X1 -> EpicColoniesConfigCommon.SINGLE_ATTACK_WEIGHT_X1.get();
            case DOUBLE -> EpicColoniesConfigCommon.DOUBLE_ATTACK_WEIGHT.get();
            case TRIPLE -> EpicColoniesConfigCommon.TRIPLE_ATTACK_WEIGHT.get();
            case QUAD -> EpicColoniesConfigCommon.QUAD_ATTACK_WEIGHT.get();
            case X5 -> EpicColoniesConfigCommon.X5_ATTACK_WEIGHT.get();
        };
    }
    public static int getDodgeWeight(DodgeWeightType type) {
        return switch (type){
            case LEFT -> EpicColoniesConfigCommon.LEFT_DODGE_WEIGHT.get();
            case RIGHT -> EpicColoniesConfigCommon.RIGHT_DODGE_WEIGHT.get();
            case BACK -> EpicColoniesConfigCommon.BACK_DODGE_WEIGHT.get();
        };
    }
    public static int getGuardWeight() {
        return EpicColoniesConfigCommon.GUARD_WEIGHT.get();
    }
    public static int getMinGuardTicks() {
        return EpicColoniesConfigCommon.MIN_GUARD_TICKS.get();
    }
    public static int getMaxGuardTicks() {
        return EpicColoniesConfigCommon.MAX_GUARD_TICKS.get();
    }
    public static float getMinAttackDist() {
        return (float)(double)EpicColoniesConfigCommon.MIN_ATTACK_DISTANCE.get();
    }
    public static float getMaxAttackDist() {
        return (float)(double)EpicColoniesConfigCommon.MAX_ATTACK_DISTANCE.get();
    }
    public record WeaponMotions(Style style, CombatBehaviors.Builder<HumanoidMobPatch<?>> behaviour , AnimationManager.AnimationAccessor<? extends StaticAnimation> idleMotion,
                                AnimationManager.AnimationAccessor<? extends StaticAnimation> walkMotion,
                                AnimationManager.AnimationAccessor<? extends StaticAnimation> jogMotion,
                                AnimationManager.AnimationAccessor<? extends StaticAnimation> runMotion) {

    }
    public record WeaponMotionDetails(WeaponCategory category, WeaponMotions[] motions){

    }
    private static boolean notGuarding(Object p) {
        return !(p instanceof AbstractExpressiveHumanoidPatch<?> e) || !e.getGuard().isGuarding();
    }
    @SuppressWarnings("unchecked")
    protected static CombatBehaviors.BehaviorSeries.Builder createGuardBehaviourSeries(float weight, int minTicks, int maxTicks) {
        CombatBehaviors.Behavior.Builder behaviour = CombatBehaviors.Behavior.builder()
                .withinEyeHeight().withinDistance(0, 4)
                .custom(p -> p instanceof AbstractExpressiveHumanoidPatch<?> e && e.getGuard().canStartGuard())
                .behavior(p -> {
                    if (p instanceof AbstractExpressiveHumanoidPatch<?> e)
                        e.getGuard().startGuard(minTicks + e.getOriginal().getRandom().nextInt(maxTicks - minTicks + 1));
                });
        CombatBehaviors.BehaviorSeries.Builder series = CombatBehaviors.BehaviorSeries.builder().weight(weight).canBeInterrupted(false).nextBehavior(behaviour);

        // Live weight: citizens scale it with the block-attacks research, other mobs keep the configured value
        return withDynamicWeight(series, p -> p instanceof AbstractExpressiveHumanoidPatch<?> e ? e.getGuardWeight(weight) : weight);
    }

    /**
     * Gives a behaviour series a weight that is re-evaluated (for the choosing mob) every time Epic Fight picks a new
     * series, instead of the fixed {@code .weight(...)} value. Return 0 or less to skip the series for that pick.
     * The fixed weight is still used if the mixins aren't applied, so keep setting it.
     */
    @SuppressWarnings("rawtypes")
    public static CombatBehaviors.BehaviorSeries.Builder withDynamicWeight(CombatBehaviors.BehaviorSeries.Builder series, ToDoubleFunction<MobPatch<?>> weightFunction) {
        ((IDynamicBehaviorWeight) series).epicColonies$setWeightFunction(weightFunction);
        return series;
    }

    @SuppressWarnings("unchecked")
    protected static CombatBehaviors.BehaviorSeries.Builder createBehaviourSeries(float weight, DynamicBehaviour... dynamicBehaviours){
        CombatBehaviors.BehaviorSeries.Builder behaviorSeries = CombatBehaviors.BehaviorSeries.builder().weight(weight).canBeInterrupted(false);
        for(DynamicBehaviour dynamicBehaviour : dynamicBehaviours){
            CombatBehaviors.Behavior.Builder behaviour = CombatBehaviors.Behavior.builder().withinEyeHeight().animationBehavior(dynamicBehaviour.animationAccessor).withinDistance(dynamicBehaviour.distance.getFirst(), dynamicBehaviour.distance.getSecond());
            if(dynamicBehaviour.randomChance != -1){
                behaviour.randomChance(dynamicBehaviour.randomChance);
            }
            behaviorSeries.nextBehavior(behaviour);
        }
        return behaviorSeries;
    }


    public static class DynamicBehaviour{
        AnimationManager.AnimationAccessor<? extends StaticAnimation> animationAccessor;
        public final Pair<Float, Float> distance;
        public final float randomChance;

        public DynamicBehaviour(Builder builder){
            this.distance = builder.distance;
            this.randomChance = builder.randomChance;
            this.animationAccessor = builder.animation;
        }

        public static Builder of(AnimationManager.AnimationAccessor<? extends StaticAnimation> animations) {
            return new Builder(animations);
        }
        public static class Builder{
            public AnimationManager.AnimationAccessor<? extends StaticAnimation> animation = null;
            public Pair<Float, Float> distance = new Pair<>(1F, 2.75F);
            public float randomChance = -1;



            private Builder(AnimationManager.AnimationAccessor<? extends StaticAnimation> animation) {
                this.animation = animation;
            }

            public Builder distanceMinMax(float min, float max){
                distance = new Pair<>(min, max);
                return this;
            }
            public Builder randomChance(float chance){
                randomChance = chance;
                return this;
            }

            public DynamicBehaviour build(){
                return new DynamicBehaviour(this);
            }
        }
    }
    public static CompatMobCombatBehaviours.WeaponMotions motion(Style style, CombatBehaviors.Builder<HumanoidMobPatch<?>> behaviour,
                                                                 AnimationManager.AnimationAccessor<? extends StaticAnimation> idle,
                                                                 AnimationManager.AnimationAccessor<? extends StaticAnimation> walk,
                                                                 AnimationManager.AnimationAccessor<? extends StaticAnimation> run) {
        return new CompatMobCombatBehaviours.WeaponMotions(style, behaviour, idle, walk, idle, run);
    }
    public static CompatMobCombatBehaviours.WeaponMotions motion(Style style, CombatBehaviors.Builder<HumanoidMobPatch<?>> behaviour,
                                                                 AnimationManager.AnimationAccessor<? extends StaticAnimation> idle,
                                                                 AnimationManager.AnimationAccessor<? extends StaticAnimation> walk,
                                                                 AnimationManager.AnimationAccessor<? extends StaticAnimation> jog,
                                                                 AnimationManager.AnimationAccessor<? extends StaticAnimation> run) {
        return new CompatMobCombatBehaviours.WeaponMotions(style, behaviour, idle, walk, jog, run);
    }

    public static CompatMobCombatBehaviours.WeaponMotionDetails register(
            WeaponCategory category,
            CompatMobCombatBehaviours.WeaponMotions... motions) {
        CompatMobCombatBehaviours.WeaponMotionDetails pair =
                new CompatMobCombatBehaviours.WeaponMotionDetails(category, motions);
        behaviourList.add(pair);
        return pair;
    }

}
