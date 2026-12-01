package net.kenji.epic_colonies.gameasset.behaviours;

import net.kenji.epic_colonies.gameasset.EpicColoniesWeaponCategory;
import net.kenji.epic_colonies.gameasset.patch.EpicColoniesStyles;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.world.capabilities.entitypatch.HumanoidMobPatch;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.entity.ai.goal.CombatBehaviors;

public class CompatMobCombatBehaviours extends CombatBehaviourBase{



    public static CombatBehaviors.Builder<HumanoidMobPatch<?>> swordOneHandBehaviour;
    public static CombatBehaviors.Builder<HumanoidMobPatch<?>> swordDualBehaviour;

    public static CombatBehaviors.Builder<HumanoidMobPatch<?>> daggerBehaviour;
    public static CombatBehaviors.Builder<HumanoidMobPatch<?>> daggerDualBehaviour;
    public static CombatBehaviors.Builder<HumanoidMobPatch<?>> daggerBehaviourRanged;

    public static CombatBehaviors.Builder<HumanoidMobPatch<?>> axeBehaviour;


    public static CombatBehaviors.Builder<HumanoidMobPatch<?>> tachiBehaviour;
    public static CombatBehaviors.Builder<HumanoidMobPatch<?>> longswordOneHandBehaviour;
    public static CombatBehaviors.Builder<HumanoidMobPatch<?>> longswordTwoHandBehaviour;

    public static CombatBehaviors.Builder<HumanoidMobPatch<?>> greatswordBehaviour;

    public static CombatBehaviors.Builder<HumanoidMobPatch<?>> spearOneHandBehaviour;
    public static CombatBehaviors.Builder<HumanoidMobPatch<?>> spearTwoHandBehaviour;

    public static CombatBehaviors.Builder<HumanoidMobPatch<?>> katanaBehaviour;


    /// ===MAIN MOTIONS=== ///
    public static WeaponMotionDetails HUMANOID_SWORD;
    public static WeaponMotionDetails HUMANOID_SWORD_DUAL;

    public static WeaponMotionDetails HUMANOID_DAGGER;
    public static WeaponMotionDetails HUMANOID_DAGGER_DUAL;
    public static WeaponMotionDetails HUMANOID_DAGGER_RANGED;

    public static WeaponMotionDetails HUMANOID_LONGSWORD;
    public static WeaponMotionDetails HUMANOID_GREATSWORD;
    public static WeaponMotionDetails HUMANOID_TACHI;
    public static WeaponMotionDetails HUMANOID_SPEAR;
    public static WeaponMotionDetails HUMANOID_UCHIGATANA;

    /// ===WOM-COMPAT-MOTIONS=== ///
    public static WeaponMotionDetails HUMANOID_AGONY;
    public static WeaponMotionDetails HUMANOID_RUINE;
    public static WeaponMotionDetails HUMANOID_TORMENT;
    public static WeaponMotionDetails HUMANOID_STAFF;
    public static WeaponMotionDetails HUMANOID_SATSUJIN;
    public static WeaponMotionDetails HUMANOID_ENDERBLASTER;
    public static WeaponMotionDetails HUMANOID_CLAWED_GAUNTLET;
    public static WeaponMotionDetails HUMANOID_ANTITHEUS;
    public static WeaponMotionDetails HUMANOID_HERRSCHER;
    public static WeaponMotionDetails HUMANOID_MOONLESS;
    public static WeaponMotionDetails HUMANOID_SOLAR;
    public static WeaponMotionDetails HUMANOID_NAPOLEON;
    public static WeaponMotionDetails HUMANOID_EVIL_TACHI;
    public static WeaponMotionDetails HUMANOID_ORBIT;
    public static WeaponMotionDetails HUMANOID_NOVA;
    public static WeaponMotionDetails HUMANOID_BLACKSTAR;

    /// ===CDMOVESET-COMPAT-MOTIONS=== ///
    public static WeaponMotionDetails HUMANOID_S_SWORD;
    public static WeaponMotionDetails HUMANOID_S_SWORD_DUAL;
    public static WeaponMotionDetails HUMANOID_S_DAGGER;
    public static WeaponMotionDetails HUMANOID_S_DAGGER_DUAL;
    public static WeaponMotionDetails HUMANOID_AXE;

    public static WeaponMotionDetails HUMANOID_S_TACHI;
    public static WeaponMotionDetails HUMANOID_S_LONGSWORD;
    public static WeaponMotionDetails HUMANOID_S_SPEAR;
    public static WeaponMotionDetails HUMANOID_S_GREATSWORD;
    /// ===EFN-COMPAT-MOTIONS=== ///
    public static WeaponMotionDetails HUMANOID_YAMATO;
    public static WeaponMotionDetails HUMANOID_HF_MURASAMA;
    public static WeaponMotionDetails HUMANOID_CRESCENTMOON;
    public static WeaponMotionDetails HUMANOID_BEASTCLAWS;
    public static WeaponMotionDetails HUMANOID_SCYTH;
    public static WeaponMotionDetails HUMANOID_BLOODLUST;
    public static WeaponMotionDetails HUMANOID_KUSABIMARU;
    public static WeaponMotionDetails HUMANOID_BROADBLADE;
    public static WeaponMotionDetails HUMANOID_SHORTSWORD;
    public static WeaponMotionDetails HUMANOID_RUINSGREATSWORD;
    public static WeaponMotionDetails HUMANOID_THORNWHEEL;
    public static WeaponMotionDetails HUMANOID_MEENLANCE;
    public static WeaponMotionDetails HUMANOID_AETHERIAL_DUSK;
    public static WeaponMotionDetails HUMANOID_EXSILIUMGLADIUS;
    public static WeaponMotionDetails HUMANOID_PIONEER;



    public static void initEpicFightWeaponMotions() {
        buildMotions();

        HUMANOID_SWORD = register(
                CapabilityItem.WeaponCategories.SWORD,
                motion(CapabilityItem.Styles.ONE_HAND, swordOneHandBehaviour, Animations.BIPED_HOLD_LONGSWORD, Animations.BIPED_WALK, Animations.BIPED_RUN),
                motion(CapabilityItem.Styles.TWO_HAND, swordDualBehaviour, Animations.BIPED_HOLD_DUAL_WEAPON, Animations.BIPED_HOLD_DUAL_WEAPON, Animations.BIPED_RUN_DUAL)
        );
        HUMANOID_DAGGER = register(
                CapabilityItem.WeaponCategories.DAGGER,
                motion(CapabilityItem.Styles.ONE_HAND, daggerBehaviour, Animations.BIPED_IDLE, Animations.BIPED_WALK, Animations.BIPED_HOLD_SPEAR, Animations.BIPED_RUN),
                motion(CapabilityItem.Styles.TWO_HAND, daggerDualBehaviour, Animations.BIPED_HOLD_DUAL_WEAPON, Animations.BIPED_HOLD_DUAL_WEAPON, Animations.BIPED_RUN_DUAL),
                motion(EpicColoniesStyles.ONE_HAND_CLOSE_RANGE, daggerBehaviourRanged, Animations.BIPED_IDLE, Animations.BIPED_WALK, Animations.BIPED_HOLD_SPEAR, Animations.BIPED_RUN)
        );
        HUMANOID_AXE = register(
                CapabilityItem.WeaponCategories.AXE,
                motion(CapabilityItem.Styles.ONE_HAND, axeBehaviour, Animations.BIPED_IDLE, Animations.BIPED_WALK, Animations.BIPED_RUN)
        );
        HUMANOID_LONGSWORD = register(
                CapabilityItem.WeaponCategories.LONGSWORD,
                motion(CapabilityItem.Styles.ONE_HAND, longswordOneHandBehaviour, Animations.BIPED_HOLD_LONGSWORD, Animations.BIPED_WALK_LONGSWORD, Animations.BIPED_HOLD_SPEAR, Animations.BIPED_RUN_LONGSWORD),
                motion(CapabilityItem.Styles.TWO_HAND, longswordTwoHandBehaviour, Animations.BIPED_HOLD_LONGSWORD, Animations.BIPED_WALK_LONGSWORD, Animations.BIPED_HOLD_SPEAR, Animations.BIPED_RUN_LONGSWORD)
        );

        HUMANOID_TACHI = register(
                CapabilityItem.WeaponCategories.TACHI,
                motion(CapabilityItem.Styles.TWO_HAND, tachiBehaviour, Animations.BIPED_HOLD_TACHI, Animations.BIPED_HOLD_TACHI, Animations.BIPED_RUN_SPEAR)
        );
        HUMANOID_SPEAR = register(
                CapabilityItem.WeaponCategories.SPEAR,
                motion(CapabilityItem.Styles.ONE_HAND, spearOneHandBehaviour, Animations.BIPED_HOLD_TACHI, Animations.BIPED_HOLD_TACHI, Animations.BIPED_RUN_SPEAR),
                motion(CapabilityItem.Styles.TWO_HAND, spearTwoHandBehaviour, Animations.BIPED_HOLD_TACHI, Animations.BIPED_HOLD_TACHI, Animations.BIPED_RUN_SPEAR)
        );
        HUMANOID_GREATSWORD = register(
                CapabilityItem.WeaponCategories.GREATSWORD,
                motion(CapabilityItem.Styles.TWO_HAND, greatswordBehaviour, Animations.BIPED_HOLD_GREATSWORD, Animations.BIPED_HOLD_GREATSWORD, Animations.BIPED_RUN_GREATSWORD)
        );
        HUMANOID_UCHIGATANA = register(
                CapabilityItem.WeaponCategories.UCHIGATANA,
                motion(CapabilityItem.Styles.TWO_HAND, katanaBehaviour, Animations.BIPED_HOLD_UCHIGATANA, Animations.BIPED_HOLD_UCHIGATANA, Animations.BIPED_RUN_UCHIGATANA)
        );
    }
    @SuppressWarnings("unchecked")
    private static void buildMotions(){
        swordOneHandBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        swordDualBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_DUAL_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        daggerBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_AUTO1).distanceMinMax(1, 2).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_AUTO2).distanceMinMax(1, 2).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_AUTO3).distanceMinMax(1, 2).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_AUTO1).distanceMinMax(1, 2).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_AUTO1).distanceMinMax(1, 2).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        );
        daggerBehaviourRanged = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(18, CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_AUTO1).distanceMinMax(1, 2).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(16, CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_AUTO1).distanceMinMax(1, 2).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        );
        daggerDualBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_DUAL_AUTO1).distanceMinMax(1, 2).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_DUAL_AUTO2).distanceMinMax(1, 2).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_DUAL_AUTO3).distanceMinMax(1, 2).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_DUAL_AUTO1).distanceMinMax(1, 2).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_DUAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_DUAL_AUTO1).distanceMinMax(1, 2).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_DUAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_DUAL_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_DUAL_AUTO1).distanceMinMax(1, 2).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_DUAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_DUAL_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.DAGGER_DUAL_AUTO4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        );
        axeBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.AXE_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.SWORD_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        tachiBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.TACHI_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.TACHI_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.TACHI_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.TACHI_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.TACHI_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.TACHI_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.TACHI_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.TACHI_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));


        longswordOneHandBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.LONGSWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.LONGSWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.LONGSWORD_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.LONGSWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.LONGSWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.LONGSWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.LONGSWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.LONGSWORD_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        longswordTwoHandBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.LONGSWORD_LIECHTENAUER_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.LONGSWORD_LIECHTENAUER_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.LONGSWORD_LIECHTENAUER_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.LONGSWORD_LIECHTENAUER_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.LONGSWORD_LIECHTENAUER_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.LONGSWORD_LIECHTENAUER_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.LONGSWORD_LIECHTENAUER_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.LONGSWORD_LIECHTENAUER_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));


        spearOneHandBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X1), CombatBehaviourBase.DynamicBehaviour.of(Animations.SPEAR_ONEHAND_AUTO).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        spearTwoHandBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X2), CombatBehaviourBase.DynamicBehaviour.of(Animations.SPEAR_TWOHAND_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X2), CombatBehaviourBase.DynamicBehaviour.of(Animations.SPEAR_TWOHAND_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.SPEAR_TWOHAND_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.SPEAR_TWOHAND_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        greatswordBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X2), CombatBehaviourBase.DynamicBehaviour.of(Animations.GREATSWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X2), CombatBehaviourBase.DynamicBehaviour.of(Animations.GREATSWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.GREATSWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.GREATSWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        katanaBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.UCHIGATANA_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.UCHIGATANA_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), CombatBehaviourBase.DynamicBehaviour.of(Animations.UCHIGATANA_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.UCHIGATANA_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.UCHIGATANA_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), CombatBehaviourBase.DynamicBehaviour.of(Animations.UCHIGATANA_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.UCHIGATANA_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), CombatBehaviourBase.DynamicBehaviour.of(Animations.UCHIGATANA_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), CombatBehaviourBase.DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

    }
}
