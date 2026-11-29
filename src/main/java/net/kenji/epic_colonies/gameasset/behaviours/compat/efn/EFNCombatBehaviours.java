package net.kenji.epic_colonies.gameasset.behaviours.compat.efn;


import com.hm.efn.gameasset.EFNWeaponCapabilityPresets;
import com.hm.efn.gameasset.EFNWeaponCategories;
import com.hm.efn.gameasset.animations.*;
import com.hm.efn.gameasset.combos.*;
import net.kenji.epic_colonies.gameasset.EpicColoniesWeaponCategory;
import net.kenji.epic_colonies.gameasset.behaviours.CombatBehaviourBase;
import net.kenji.epic_colonies.gameasset.behaviours.CompatMobCombatBehaviours;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.world.capabilities.entitypatch.HumanoidMobPatch;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.entity.ai.goal.CombatBehaviors;

public class EFNCombatBehaviours extends CombatBehaviourBase {

    static CombatBehaviors.Builder<HumanoidMobPatch<?>> yamatoBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> hfMurasamaBehaviour;

    static CombatBehaviors.Builder<HumanoidMobPatch<?>> crescentmoonBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> beastClawsBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> scythBehaviour;

    static CombatBehaviors.Builder<HumanoidMobPatch<?>> bloodlustBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> kusabimaruBehaviour;

    static CombatBehaviors.Builder<HumanoidMobPatch<?>> broadbladeBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> shortswordBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> ruinsgreatswordBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> thornwheelBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> meenlanceBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> aetherialduskBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> exsiliumgladiusBehaviour;
    static CombatBehaviors.Builder<HumanoidMobPatch<?>> pioneerBehaviour;



    @SuppressWarnings("unchecked")
    public static void init(){
        buildMotions();
        CompatMobCombatBehaviours.HUMANOID_YAMATO = register(
                EFNWeaponCategories.EFN_YAMATO,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, yamatoBehaviour, EFNYamatoAnimations.YAMATO_IDLE, EFNYamatoAnimations.YAMATO_WALK, EFNYamatoAnimations.YAMATO_RUN, EFNYamatoAnimations.YAMATO_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_HF_MURASAMA = register(
                EFNWeaponCategories.EFN_HF_MURASAMA,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, hfMurasamaBehaviour, EFNMurasamaAnimations.HF_MURASAMA_IDLE_COMBAT, EFNMurasamaAnimations.HF_MURASAMA_WALK_COMBAT, EFNMurasamaAnimations.HF_MURASAMA_RUN_COMBAT_2, EFNMurasamaAnimations.HF_MURASAMA_RUN_COMBAT_2)
        );
        CompatMobCombatBehaviours.HUMANOID_CRESCENTMOON = register(
                EpicColoniesWeaponCategory.EFN_CRESCENTMOON,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, crescentmoonBehaviour, EFNFalchionAnimations.FALCHION_IDLE, EFNFalchionAnimations.FALCHION_WALK, EFNFalchionAnimations.FALCHION_RUN, EFNFalchionAnimations.FALCHION_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_BEASTCLAWS = register(
                EpicColoniesWeaponCategory.EFN_BEASTCLAWS,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, beastClawsBehaviour, EFNClawAnimations.NF_CLAW_IDLE, EFNClawAnimations.NF_CLAW_WALK, EFNClawAnimations.NF_CLAW_RUN, EFNClawAnimations.NF_CLAW_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_SCYTH = register(
                EpicColoniesWeaponCategory.EFN_SCYTH,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, scythBehaviour, EFNScytheAnimations.SCYTHE_IDLE_COMBAT, EFNScytheAnimations.SCYTHE_WALK_COMBAT, EFNScytheAnimations.SCYTHE_RUN_NORMAL, EFNScytheAnimations.SCYTHE_RUN_COMBAT)
        );
        CompatMobCombatBehaviours.HUMANOID_BLOODLUST = register(
                EpicColoniesWeaponCategory.EFN_BLOODLUST,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, bloodlustBehaviour, EFNTachiAnimations.NF_TACHI_IDLE, EFNTachiAnimations.NF_TACHI_WALK, EFNTachiAnimations.NF_TACHI_RUN, EFNTachiAnimations.NF_TACHI_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_KUSABIMARU = register(
                EpicColoniesWeaponCategory.EFN_KUSABIMARU,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.ONE_HAND, kusabimaruBehaviour, EFNSekiroAnimations.KUSABIMARU_IDLE, EFNSwordAnimations.NF_SWORD_WALK, EFNSwordAnimations.NF_SWORD_RUN, EFNSwordAnimations.NF_SWORD_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_BROADBLADE = register(
                EpicColoniesWeaponCategory.EFN_BROADBLADE,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, broadbladeBehaviour, EFNBroadBladeAnimations.BROADBLADE_IDLE, EFNBroadBladeAnimations.BROADBLADE_WALK, EFNBroadBladeAnimations.BROADBLADE_RUN, EFNBroadBladeAnimations.BROADBLADE_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_SHORTSWORD = register(
                EpicColoniesWeaponCategory.EFN_SHORTSWORD,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.ONE_HAND, shortswordBehaviour, EFNSwordAnimations.NF_SWORD_IDLE, EFNSwordAnimations.NF_SWORD_WALK, EFNSwordAnimations.NF_SWORD_RUN, EFNSwordAnimations.NF_SWORD_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_RUINSGREATSWORD = register(
                EpicColoniesWeaponCategory.EFN_RUINSGREATSWORD,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, ruinsgreatswordBehaviour, EFNGreatSwordAnimations.NG_GREATSWORD_IDLE, EFNGreatSwordAnimations.NG_GREATSWOED_WALK, EFNGreatSwordAnimations.NG_GREATSWORD_RUN, EFNGreatSwordAnimations.NG_GREATSWORD_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_THORNWHEEL = register(
                EpicColoniesWeaponCategory.EFN_THORNWHEEL,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.ONE_HAND, thornwheelBehaviour, EFNThornWheelAnimations.THORNWHEEL_IDLE, EFNGreatSwordAnimations.NG_GREATSWOED_WALK, EFNGreatSwordAnimations.NG_GREATSWORD_RUN, EFNGreatSwordAnimations.NG_GREATSWORD_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_MEENLANCE = register(
                EpicColoniesWeaponCategory.EFN_MEENLANCE,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, meenlanceBehaviour, EFNLanceAnimations.NF_MEEN_IDLE, EFNLanceAnimations.NF_MEEN_WALK, EFNLanceAnimations.NF_MEEN_RUN, EFNLanceAnimations.NF_MEEN_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_AETHERIAL_DUSK = register(
                EpicColoniesWeaponCategory.EFN_AETHERIAL_DUSK,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, aetherialduskBehaviour, EFNDualSwordAnimations.NF_DUAL_IDLE, EFNDualSwordAnimations.NF_DUAL_WALK, EFNDualSwordAnimations.NF_DUAL_RUN, EFNDualSwordAnimations.NF_DUAL_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_EXSILIUMGLADIUS = register(
                EpicColoniesWeaponCategory.EFN_EXSILIUMGLADIUS,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, exsiliumgladiusBehaviour, EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_IDLE, EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_WALK, EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_RUN, EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_RUN)
        );
        CompatMobCombatBehaviours.HUMANOID_PIONEER = register(
                EpicColoniesWeaponCategory.EFN_PIONEER,
                CompatMobCombatBehaviours.motion(CapabilityItem.Styles.TWO_HAND, pioneerBehaviour, EFNSwordAnimations.NF_SWORD_IDLE, EFNSwordAnimations.NF_SWORD_WALK, EFNSwordAnimations.NF_SWORD_RUN, EFNSwordAnimations.NF_SWORD_RUN)
        );
    }
    @SuppressWarnings("unchecked")
    private static void buildMotions(){
        yamatoBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNYamatoAnimations.YAMATO_NORMAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNYamatoAnimations.YAMATO_NORMAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNYamatoAnimations.YAMATO_NORMAL_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(EFNYamatoAnimations.YAMATO_NORMAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNYamatoAnimations.YAMATO_NORMAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(EFNYamatoAnimations.YAMATO_NORMAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNYamatoAnimations.YAMATO_NORMAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNYamatoAnimations.YAMATO_EXTEND_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(EFNYamatoAnimations.YAMATO_NORMAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNYamatoAnimations.YAMATO_NORMAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNYamatoAnimations.YAMATO_EXTEND_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNYamatoAnimations.YAMATO_EXTEND_AUTO4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.X5), DynamicBehaviour.of(EFNYamatoAnimations.YAMATO_NORMAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNYamatoAnimations.YAMATO_NORMAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNYamatoAnimations.YAMATO_EXTEND_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNYamatoAnimations.YAMATO_EXTEND_AUTO4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNYamatoAnimations.YAMATO_EXTEND_AUTO5).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(EFNDodgeAnimations.YAMATO_STEP_B).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(EFNDodgeAnimations.YAMATO_STEP_L).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(EFNDodgeAnimations.YAMATO_STEP_R).distanceMinMax(0, 1.8F).build())
        );
        hfMurasamaBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNMurasamaAnimations.HF_MURASAMA_X).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNMurasamaAnimations.HF_MURASAMA_XX).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNMurasamaAnimations.HF_MURASAMA_XXX).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(EFNMurasamaAnimations.HF_MURASAMA_X).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNMurasamaAnimations.HF_MURASAMA_XX).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(EFNMurasamaAnimations.HF_MURASAMA_X).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNMurasamaAnimations.HF_MURASAMA_XX).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNMurasamaAnimations.HF_MURASAMA_XXX).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(EFNMurasamaAnimations.HF_MURASAMA_X).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNMurasamaAnimations.HF_MURASAMA_XX).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNMurasamaAnimations.HF_MURASAMA_XXX).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNMurasamaAnimations.HF_MURASAMA_XXXX).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.X5), DynamicBehaviour.of(EFNMurasamaAnimations.HF_MURASAMA_X).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNMurasamaAnimations.HF_MURASAMA_XX).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNMurasamaAnimations.HF_MURASAMA_XXX).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNMurasamaAnimations.HF_MURASAMA_XXXX).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNMurasamaAnimations.HF_MURASAMA_XXXY).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(EFNDodgeAnimations.MURASAMA_ROLL_B).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));
        crescentmoonBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNFalchionAnimations.FALCHION_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNFalchionAnimations.FALCHION_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNFalchionAnimations.FALCHION_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(EFNFalchionAnimations.FALCHION_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNFalchionAnimations.FALCHION_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(EFNFalchionAnimations.FALCHION_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNFalchionAnimations.FALCHION_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNFalchionAnimations.FALCHION_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(EFNFalchionAnimations.FALCHION_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNFalchionAnimations.FALCHION_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNFalchionAnimations.FALCHION_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNFalchionAnimations.FALCHION_EX1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.X5), DynamicBehaviour.of(EFNFalchionAnimations.FALCHION_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNFalchionAnimations.FALCHION_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNFalchionAnimations.FALCHION_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNFalchionAnimations.FALCHION_EX1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNFalchionAnimations.FALCHION_EX2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(EFNDodgeAnimations.MURASAMA_ROLL_B).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        beastClawsBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNClawAnimations.NF_CLAW_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNClawAnimations.NF_CLAW_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNClawAnimations.NF_CLAW_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(EFNClawAnimations.NF_CLAW_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNClawAnimations.NF_CLAW_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(EFNClawAnimations.NF_CLAW_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNClawAnimations.NF_CLAW_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNClawAnimations.NF_CLAW_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(EFNDodgeAnimations.MURASAMA_ROLL_B).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        scythBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNScytheAnimations.SCYTHE_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNScytheAnimations.SCYTHE_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNScytheAnimations.SCYTHE_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(EFNScytheAnimations.SCYTHE_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNScytheAnimations.SCYTHE_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(EFNScytheAnimations.SCYTHE_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNScytheAnimations.SCYTHE_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNScytheAnimations.SCYTHE_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(EFNScytheAnimations.SCYTHE_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNScytheAnimations.SCYTHE_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNScytheAnimations.SCYTHE_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNScytheAnimations.SCYTHE_AUTO4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.X5), DynamicBehaviour.of(EFNScytheAnimations.SCYTHE_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNScytheAnimations.SCYTHE_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNScytheAnimations.SCYTHE_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNScytheAnimations.SCYTHE_AUTO4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNScytheAnimations.SCYTHE_AUTO5).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(EFNDodgeAnimations.MURASAMA_ROLL_B).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));
        bloodlustBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNTachiAnimations.NF_TACHI_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNTachiAnimations.NF_TACHI_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNTachiAnimations.NF_TACHI_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(EFNTachiAnimations.NF_TACHI_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNTachiAnimations.NF_TACHI_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(EFNTachiAnimations.NF_TACHI_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNTachiAnimations.NF_TACHI_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNTachiAnimations.NF_TACHI_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(EFNTachiAnimations.NF_TACHI_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNTachiAnimations.NF_TACHI_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNTachiAnimations.NF_TACHI_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNTachiAnimations.NF_TACHI_AUTO4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.X5), DynamicBehaviour.of(EFNTachiAnimations.NF_TACHI_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNTachiAnimations.NF_TACHI_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNTachiAnimations.NF_TACHI_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNTachiAnimations.NF_TACHI_AUTO4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNTachiAnimations.NF_TACHI_AUTO5).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(EFNDodgeAnimations.MURASAMA_ROLL_B).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        kusabimaruBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNSekiroAnimations.KUSABIMARU_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNSekiroAnimations.KUSABIMARU_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNSekiroAnimations.KUSABIMARU_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(EFNSekiroAnimations.KUSABIMARU_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNSekiroAnimations.KUSABIMARU_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(EFNSekiroAnimations.KUSABIMARU_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNSekiroAnimations.KUSABIMARU_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNSekiroAnimations.KUSABIMARU_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(EFNSekiroAnimations.KUSABIMARU_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNSekiroAnimations.KUSABIMARU_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNSekiroAnimations.KUSABIMARU_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNSekiroAnimations.KUSABIMARU_AUTO4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.X5), DynamicBehaviour.of(EFNSekiroAnimations.KUSABIMARU_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNSekiroAnimations.KUSABIMARU_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNSekiroAnimations.KUSABIMARU_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNSekiroAnimations.KUSABIMARU_AUTO4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNSekiroAnimations.KUSABIMARU_AUTO5).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(EFNDodgeAnimations.MURASAMA_ROLL_B).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        broadbladeBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNBroadBladeAnimations.BROADBLADE_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNBroadBladeAnimations.BROADBLADE_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNBroadBladeAnimations.BROADBLADE_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(EFNBroadBladeAnimations.BROADBLADE_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNBroadBladeAnimations.BROADBLADE_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(EFNBroadBladeAnimations.BROADBLADE_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNBroadBladeAnimations.BROADBLADE_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNBroadBladeAnimations.BROADBLADE_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(EFNBroadBladeAnimations.BROADBLADE_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNBroadBladeAnimations.BROADBLADE_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNBroadBladeAnimations.BROADBLADE_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNBroadBladeAnimations.BROADBLADE_AUTO4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.X5), DynamicBehaviour.of(EFNBroadBladeAnimations.BROADBLADE_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNBroadBladeAnimations.BROADBLADE_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNBroadBladeAnimations.BROADBLADE_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNBroadBladeAnimations.BROADBLADE_AUTO4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNBroadBladeAnimations.BROADBLADE_AUTO5).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(EFNDodgeAnimations.MURASAMA_ROLL_B).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        shortswordBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNShortSwordAnimations.NF_SHORTSWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNShortSwordAnimations.NF_SHORTSWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNShortSwordAnimations.NF_SHORTSWORD_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(EFNShortSwordAnimations.NF_SHORTSWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNShortSwordAnimations.NF_SHORTSWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(EFNShortSwordAnimations.NF_SHORTSWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNShortSwordAnimations.NF_SHORTSWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNShortSwordAnimations.NF_SHORTSWORD_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(EFNShortSwordAnimations.NF_SHORTSWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNShortSwordAnimations.NF_SHORTSWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNShortSwordAnimations.NF_SHORTSWORD_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNShortSwordAnimations.NF_SHORTSWORD_AUTO4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.X5), DynamicBehaviour.of(EFNShortSwordAnimations.NF_SHORTSWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNShortSwordAnimations.NF_SHORTSWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNShortSwordAnimations.NF_SHORTSWORD_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNShortSwordAnimations.NF_SHORTSWORD_AUTO4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNShortSwordAnimations.NF_SHORTSWORD_AUTO5).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(EFNDodgeAnimations.MURASAMA_ROLL_B).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        ruinsgreatswordBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNGreatSwordAnimations.NG_GREATSWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNGreatSwordAnimations.NG_GREATSWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNGreatSwordAnimations.NG_GREATSWORD_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(EFNGreatSwordAnimations.NG_GREATSWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNGreatSwordAnimations.NG_GREATSWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(EFNGreatSwordAnimations.NG_GREATSWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNGreatSwordAnimations.NG_GREATSWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNGreatSwordAnimations.NG_GREATSWORD_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));
        
        thornwheelBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNThornWheelAnimations.THORNWHEEL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNThornWheelAnimations.THORNWHEEL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNThornWheelAnimations.THORNWHEEL_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(EFNThornWheelAnimations.THORNWHEEL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNThornWheelAnimations.THORNWHEEL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(EFNThornWheelAnimations.THORNWHEEL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNThornWheelAnimations.THORNWHEEL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNThornWheelAnimations.THORNWHEEL_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(EFNDodgeAnimations.MURASAMA_ROLL_B).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));
      
        meenlanceBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNLanceAnimations.NF_MEEN_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNLanceAnimations.NF_MEEN_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNLanceAnimations.NF_MEEN_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(EFNLanceAnimations.NF_MEEN_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNLanceAnimations.NF_MEEN_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(EFNLanceAnimations.NF_MEEN_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNLanceAnimations.NF_MEEN_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNLanceAnimations.NF_MEEN_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(EFNLanceAnimations.NF_MEEN_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNLanceAnimations.NF_MEEN_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNLanceAnimations.NF_MEEN_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNLanceAnimations.NF_MEEN_AUTO4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(Animations.BIPED_ROLL_BACKWARD).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        aetherialduskBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNDualSwordAnimations.NF_DUAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNDualSwordAnimations.NF_DUAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNDualSwordAnimations.NF_DUAL_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(EFNDualSwordAnimations.NF_DUAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNDualSwordAnimations.NF_DUAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(EFNDualSwordAnimations.NF_DUAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNDualSwordAnimations.NF_DUAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNDualSwordAnimations.NF_DUAL_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(EFNDualSwordAnimations.NF_DUAL_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNDualSwordAnimations.NF_DUAL_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNDualSwordAnimations.NF_DUAL_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNDualSwordAnimations.NF_DUAL_AUTO4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(EFNDodgeAnimations.MURASAMA_ROLL_B).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

        exsiliumgladiusBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_A).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_AA).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_AAA).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_A).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_AA).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_A).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_AA).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_AAA).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_A).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_AA).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_AAA).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_AAAA).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.X5), DynamicBehaviour.of(EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_A).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_AA).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_AAA).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_AAAA).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNExsiliumgladiusAnimations.EXSILIUMGLADIUS_AAAB).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(EFNDodgeAnimations.MURASAMA_ROLL_B).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));
        
        pioneerBehaviour = CombatBehaviors.builder().newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNSwordAnimations.NF_SWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNSwordAnimations.NF_SWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.SINGLE_X3), DynamicBehaviour.of(EFNSwordAnimations.NF_SWORD_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.DOUBLE), DynamicBehaviour.of(EFNSwordAnimations.NF_SWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNSwordAnimations.NF_SWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.TRIPLE), DynamicBehaviour.of(EFNSwordAnimations.NF_SWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNSwordAnimations.NF_SWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNSwordAnimations.NF_SWORD_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getAttackWeight(AttackWeightType.QUAD), DynamicBehaviour.of(EFNSwordAnimations.NF_SWORD_AUTO1).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNSwordAnimations.NF_SWORD_AUTO2).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNSwordAnimations.NF_SWORD_AUTO3).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build(), DynamicBehaviour.of(EFNSwordAnimations.NF_SWORD_AUTO4).distanceMinMax(getMinAttackDist(), getMaxAttackDist()).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.BACK), DynamicBehaviour.of(EFNDodgeAnimations.MURASAMA_ROLL_B).distanceMinMax(0, 1.5F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.LEFT), DynamicBehaviour.of(Animations.BIPED_STEP_LEFT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(
                createBehaviourSeries(getDodgeWeight(DodgeWeightType.RIGHT), DynamicBehaviour.of(Animations.BIPED_STEP_RIGHT).distanceMinMax(0, 1.8F).build())
        ).newBehaviorSeries(createGuardBehaviourSeries(getGuardWeight(), getMinGuardTicks(), getMaxGuardTicks()));

    }
}
