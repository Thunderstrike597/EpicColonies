package net.kenji.epic_colonies.gameasset.behaviours.compat.wom;


import net.kenji.epic_colonies.gameasset.EpicColoniesWeaponCategory;
import net.kenji.epic_colonies.gameasset.behaviours.CombatBehaviourBase;
import net.kenji.epic_colonies.gameasset.behaviours.CompatMobCombatBehaviours;
import reascer.wom.gameasset.WOMAnimations;
import reascer.wom.gameasset.animations.weapons.*;
import reascer.wom.world.capabilities.item.WOMWeaponCategories;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.world.capabilities.entitypatch.HumanoidMobPatch;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.entity.ai.goal.CombatBehaviors;

public class WomCombatBehaviours extends CombatBehaviourBase {

    static CombatBehaviors.Builder<HumanoidMobPatch<?>> agonyBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> ruineBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> tormentBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> staffBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> satsujinBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> enderblasterOneHandBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> enderblasterTwoHandBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> clawedGauntletOneHandBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> clawedGauntletTwoHandBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> antitheusBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> herrscherOneHandBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> herrscherTwoHandBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> moonlessBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> solarBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> napoleonBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> evilTachiBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> orbitBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> novaOneHandBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> novaTwoHandBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> blackstarBehaviour;


    @SuppressWarnings("unchecked")
    public static void init(){
        buildMotions();
        CompatMobCombatBehaviours.HUMANOID_AGONY = register(
                WOMWeaponCategories.AGONY,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, agonyBehaviour, AnimsAgony.AGONY_IDLE, AnimsAgony.AGONY_WALK, AnimsAgony.AGONY_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_RUINE = register(
                WOMWeaponCategories.RUINE,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, ruineBehaviour, AnimsRuine.RUINE_IDLE, AnimsRuine.RUINE_WALK, AnimsRuine.RUINE_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_TORMENT = register(
                WOMWeaponCategories.TORMENT,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, tormentBehaviour, WOMAnimations.TORMENT_IDLE, WOMAnimations.TORMENT_WALK, WOMAnimations.TORMENT_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_STAFF = register(
                WOMWeaponCategories.STAFF,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, staffBehaviour, WOMAnimations.STAFF_IDLE, WOMAnimations.STAFF_IDLE, WOMAnimations.STAFF_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_SATSUJIN = register(
                EpicColoniesWeaponCategory.WOM_SATSUJIN,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, satsujinBehaviour, AnimsSatsujin.SATSUJIN_IDLE, AnimsSatsujin.SATSUJIN_WALK, AnimsSatsujin.SATSUJIN_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_ENDERBLASTER = register(
                WOMWeaponCategories.ENDERBLASTER,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.ONE_HAND, enderblasterOneHandBehaviour, AnimsEnderblaster.ENDERBLASTER_ONEHAND_IDLE, AnimsEnderblaster.ENDERBLASTER_ONEHAND_WALK, AnimsEnderblaster.ENDERBLASTER_ONEHAND_RUN),
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, enderblasterTwoHandBehaviour, AnimsEnderblaster.ENDERBLASTER_TWOHAND_IDLE, AnimsEnderblaster.ENDERBLASTER_TWOHAND_WALK, AnimsEnderblaster.ENDERBLASTER_ONEHAND_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_CLAWED_GAUNTLET = register(
                EpicColoniesWeaponCategory.WOM_CLAWED_GAUNTLET,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.ONE_HAND, clawedGauntletOneHandBehaviour, AnimsEnderblaster.ENDERBLASTER_ONEHAND_IDLE, AnimsEnderblaster.ENDERBLASTER_ONEHAND_WALK, Animations.BIPED_RUN),
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, clawedGauntletTwoHandBehaviour, AnimsEnderblaster.ENDERBLASTER_TWOHAND_IDLE, AnimsEnderblaster.ENDERBLASTER_TWOHAND_WALK, Animations.BIPED_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_ANTITHEUS = register(
                WOMWeaponCategories.ANTITHEUS,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, antitheusBehaviour, WOMAnimations.ANTITHEUS_IDLE, WOMAnimations.ANTITHEUS_WALK, WOMAnimations.ANTITHEUS_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_HERRSCHER = register(
                EpicColoniesWeaponCategory.WOM_HERRSCHER,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.ONE_HAND, herrscherOneHandBehaviour, AnimsHerrscher.HERRSCHER_IDLE, AnimsHerrscher.HERRSCHER_WALK, AnimsHerrscher.HERRSCHER_RUN),
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, herrscherTwoHandBehaviour, Animations.BIPED_HOLD_DUAL_WEAPON, Animations.BIPED_HOLD_DUAL_WEAPON, Animations.BIPED_RUN_DUAL)
        );
        CompatMobCombatBehaviours.HUMANOID_MOONLESS = register(
                WOMWeaponCategories.MOONLESS,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, moonlessBehaviour, AnimsMoonless.MOONLESS_IDLE, AnimsMoonless.MOONLESS_WALK, AnimsMoonless.MOONLESS_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_SOLAR = register(
                EpicColoniesWeaponCategory.WOM_SOLAR,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, solarBehaviour, AnimsSolar.SOLAR_IDLE, AnimsSolar.SOLAR_WALK, AnimsSolar.SOLAR_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_NAPOLEON = register(
                WOMWeaponCategories.NAPOLEON,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, napoleonBehaviour, AnimsNapoleon.NAPOLEON_IDLE, AnimsNapoleon.NAPOLEON_WALK, AnimsNapoleon.NAPOLEON_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_EVIL_TACHI = register(
                EpicColoniesWeaponCategory.WOM_EVIL_TACHI,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, evilTachiBehaviour, Animations.BIPED_HOLD_TACHI, Animations.BIPED_HOLD_TACHI, Animations.BIPED_HOLD_TACHI)
        );
        CompatMobCombatBehaviours.HUMANOID_ORBIT = register(
                EpicColoniesWeaponCategory.WOM_ORBIT,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, orbitBehaviour, AnimsOrbit.ORBIT_IDLE, AnimsOrbit.ORBIT_WALK, AnimsOrbit.ORBIT_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_NOVA = register(
                EpicColoniesWeaponCategory.WOM_NOVA,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.ONE_HAND, novaOneHandBehaviour, AnimsRuine.RUINE_IDLE, AnimsRuine.RUINE_WALK, AnimsRuine.RUINE_RUN),
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, novaTwoHandBehaviour, AnimsNova.NOVA_IDLE, AnimsNova.NOVA_WALK, AnimsNova.NOVA_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_BLACKSTAR = register(
                EpicColoniesWeaponCategory.WOM_BLACKSTAR,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, blackstarBehaviour, WOMAnimations.STAFF_IDLE, AnimsSolar.SOLAR_WALK, WOMAnimations.STAFF_RUN)
        );
    }
    @SuppressWarnings("unchecked")
    private static void buildMotions(){
        agonyBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsAgony.AGONY_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsAgony.AGONY_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsAgony.AGONY_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(AnimsAgony.AGONY_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsAgony.AGONY_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(AnimsAgony.AGONY_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsAgony.AGONY_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsAgony.AGONY_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(AnimsAgony.AGONY_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsAgony.AGONY_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsAgony.AGONY_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsAgony.AGONY_AUTO_4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        ruineBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsRuine.RUINE_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsRuine.RUINE_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsRuine.RUINE_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(AnimsRuine.RUINE_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsRuine.RUINE_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(AnimsRuine.RUINE_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsRuine.RUINE_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsRuine.RUINE_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(AnimsRuine.RUINE_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsRuine.RUINE_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsRuine.RUINE_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsRuine.RUINE_AUTO_4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        tormentBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(WOMAnimations.TORMENT_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(WOMAnimations.TORMENT_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(WOMAnimations.TORMENT_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(WOMAnimations.TORMENT_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.TORMENT_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(WOMAnimations.TORMENT_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.TORMENT_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.TORMENT_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(WOMAnimations.TORMENT_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.TORMENT_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.TORMENT_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.TORMENT_AUTO_4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        staffBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(WOMAnimations.STAFF_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(WOMAnimations.STAFF_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(WOMAnimations.STAFF_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(WOMAnimations.STAFF_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.STAFF_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(WOMAnimations.STAFF_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.STAFF_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.STAFF_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        satsujinBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsSatsujin.SATSUJIN_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsSatsujin.SATSUJIN_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsSatsujin.SATSUJIN_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(AnimsSatsujin.SATSUJIN_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsSatsujin.SATSUJIN_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(AnimsSatsujin.SATSUJIN_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsSatsujin.SATSUJIN_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsSatsujin.SATSUJIN_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        enderblasterOneHandBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        );

        enderblasterTwoHandBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_TWOHAND_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_TWOHAND_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_TWOHAND_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_TWOHAND_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_TWOHAND_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_TWOHAND_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_TWOHAND_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_TWOHAND_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_TWOHAND_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_TWOHAND_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_TWOHAND_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_TWOHAND_AUTO_4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        );

        clawedGauntletOneHandBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(Animations.FIST_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_ONEHAND_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(Animations.FIST_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        clawedGauntletTwoHandBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(Animations.FIST_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(Animations.FIST_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_TWOHAND_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(Animations.FIST_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(Animations.FIST_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(Animations.FIST_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(Animations.FIST_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_TWOHAND_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(Animations.FIST_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(Animations.FIST_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_TWOHAND_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsEnderblaster.ENDERBLASTER_TWOHAND_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        antitheusBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(WOMAnimations.ANTITHEUS_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(WOMAnimations.ANTITHEUS_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(WOMAnimations.ANTITHEUS_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(WOMAnimations.ANTITHEUS_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.ANTITHEUS_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(WOMAnimations.ANTITHEUS_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.ANTITHEUS_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.ANTITHEUS_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(WOMAnimations.ANTITHEUS_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.ANTITHEUS_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.ANTITHEUS_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.ANTITHEUS_AUTO_4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        );

        herrscherOneHandBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsHerrscher.HERRSCHER_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsHerrscher.HERRSCHER_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsHerrscher.HERRSCHER_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(AnimsHerrscher.HERRSCHER_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsHerrscher.HERRSCHER_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(AnimsHerrscher.HERRSCHER_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsHerrscher.HERRSCHER_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsHerrscher.HERRSCHER_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        herrscherTwoHandBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        moonlessBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsMoonless.MOONLESS_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsMoonless.MOONLESS_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsMoonless.MOONLESS_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(AnimsMoonless.MOONLESS_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsMoonless.MOONLESS_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(AnimsMoonless.MOONLESS_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsMoonless.MOONLESS_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsMoonless.MOONLESS_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        solarBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsSolar.SOLAR_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsSolar.SOLAR_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsSolar.SOLAR_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(AnimsSolar.SOLAR_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsSolar.SOLAR_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(AnimsSolar.SOLAR_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsSolar.SOLAR_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsSolar.SOLAR_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(AnimsSolar.SOLAR_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsSolar.SOLAR_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsSolar.SOLAR_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsSolar.SOLAR_AUTO_4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        napoleonBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUTO_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUTO_4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        evilTachiBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(Animations.TACHI_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(Animations.TACHI_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(Animations.TACHI_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(Animations.TACHI_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(Animations.TACHI_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(Animations.TACHI_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(Animations.TACHI_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(Animations.TACHI_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        orbitBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsOrbit.ORBIT_ATTACK_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsOrbit.ORBIT_ATTACK_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsOrbit.ORBIT_ATTACK_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(AnimsOrbit.ORBIT_ATTACK_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsOrbit.ORBIT_ATTACK_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(AnimsOrbit.ORBIT_ATTACK_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsOrbit.ORBIT_ATTACK_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsOrbit.ORBIT_ATTACK_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(AnimsOrbit.ORBIT_ATTACK_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsOrbit.ORBIT_ATTACK_2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsOrbit.ORBIT_ATTACK_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsOrbit.ORBIT_ATTACK_4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        novaOneHandBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(Animations.TACHI_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(Animations.TACHI_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(Animations.TACHI_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(Animations.TACHI_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(Animations.TACHI_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(Animations.TACHI_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(Animations.TACHI_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(Animations.TACHI_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        novaTwoHandBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        blackstarBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(WOMAnimations.TORMENT_CHARGED_ATTACK_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUSTERLITZ).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.TORMENT_CHARGED_ATTACK_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.TORMENT_CHARGED_ATTACK_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUSTERLITZ).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUTO_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(WOMAnimations.TORMENT_CHARGED_ATTACK_1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUSTERLITZ).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(AnimsNapoleon.NAPOLEON_AUTO_3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

    }
}