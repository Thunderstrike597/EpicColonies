package net.kenji.epic_colonies.gameasset.patch;

import com.ldtteam.structurize.placement.StructurePlacer;
import com.minecolonies.api.colony.ICitizenData;
import com.minecolonies.api.colony.ICitizenDataView;
import com.minecolonies.api.colony.IColony;
import com.minecolonies.api.colony.jobs.IJob;
import com.minecolonies.api.entity.ai.statemachine.states.AIWorkerState;
import com.minecolonies.api.entity.ai.statemachine.states.IState;
import com.minecolonies.api.entity.citizen.AbstractEntityCitizen;
import com.minecolonies.api.research.util.ResearchConstants;
import com.minecolonies.api.util.Tuple;
import com.minecolonies.core.colony.jobs.AbstractJobGuard;
import com.minecolonies.core.colony.jobs.guard.JobKnight;
import com.minecolonies.core.colony.jobs.guard.JobRanger;
import com.minecolonies.core.entity.ai.minimal.EntityAICitizenAvoidEntity;
import com.minecolonies.core.entity.ai.minimal.EntityAIEatTask;
import com.minecolonies.core.entity.ai.workers.AbstractEntityAIStructure;
import com.minecolonies.core.entity.ai.workers.util.BuildingProgressStage;
import com.minecolonies.core.entity.ai.workers.util.BuildingStructureHandler;
import com.minecolonies.core.entity.citizen.EntityCitizen;
import com.minecolonies.core.entity.other.SittingEntity;
import com.mojang.datafixers.util.Pair;
import net.kenji.epic_colonies.EpicColonies;
import net.kenji.epic_colonies.EpicColoniesConfigCommon;
import net.kenji.epic_colonies.api.CitizenArmatureTypes;
import net.kenji.epic_colonies.api.FacialEmotionExpressions;
import net.kenji.epic_colonies.api.helpers.CitizenResearch;
import net.kenji.epic_colonies.api.interfaces.IDoMiningHeartbeat;
import net.kenji.epic_colonies.api.data.CitizenMeshCache;
import net.kenji.epic_colonies.api.handlers.CitizenGuardHandler;
import net.kenji.epic_colonies.client.meshes.EpicColoniesMesh;
import net.kenji.epic_colonies.client.meshes.EpicColoniesMeshes;
import net.kenji.epic_colonies.gameasset.EpicColoniesAnimations;
import net.kenji.epic_colonies.gameasset.EpicColoniesArmatures;
import net.kenji.epic_colonies.gameasset.EpicColoniesLivingMotions;
import net.kenji.epic_colonies.gameasset.patch.base.AbstractExpressiveHumanoidPatch;
import net.kenji.epic_colonies.mixins.AbstractEntityAiStructureAccessor;
import net.kenji.epic_colonies.mixins.LivingEntityAccessor;
import net.kenji.epic_colonies.network.ClientCitizenSyncPacket;
import net.kenji.epic_colonies.network.EpicColoniesPacketHandler;
import net.kenji.epic_colonies.network.ServerCitizenArmaturePacket;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import yesman.epicfight.api.animation.*;
import yesman.epicfight.api.animation.types.DynamicAnimation;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.client.animation.Layer;
import yesman.epicfight.api.utils.AttackResult;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.model.armature.HumanoidArmature;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

public class CitizenEntityPatch<C extends AbstractEntityCitizen> extends AbstractExpressiveHumanoidPatch<C> {

    public CitizenEntityPatch(C entity) {
        super(entity);
    }

    public LivingMotion resetMotion = null;

    private HumanoidArmature currentCitizenArmature = EpicColoniesArmatures.CITIZEN_REGULAR.get();

    public Map<IState, Integer> taskCounterMap = new HashMap<>();

    private LivingMotion lastClientCompositeMotion = null; // client-side only


    public static AssetAccessor<EpicColoniesMesh> getMeshFromTexture(AbstractEntityCitizen citizen, boolean isChild){

        if(isChild) {
            if (EpicColoniesMeshes.bigEyeTextures.contains(citizen.getTexture())) {
                if (citizen.isFemale())
                    return EpicColoniesMeshes.CHILD_FEMALE_BIG_EYES;
            }
            if (EpicColoniesMeshes.lowerEyeTextures.contains(citizen.getTexture())) {
                if (citizen.isFemale())
                    return EpicColoniesMeshes.CHILD_FEMALE_LOWER_EYES;
            }
        }
        return null;
    }


    public HumanoidArmature getCurrentCitizenArmature() {
        return currentCitizenArmature;
    }

    public void setCurrentCitizenArmatureFromArmatureType(CitizenArmatureTypes currentCitizenArmature) {
        if(this.getOriginal().level().isClientSide()){
            EpicColoniesPacketHandler.sendToServer(new ServerCitizenArmaturePacket(this.getOriginal().getUUID(), CitizenArmatureTypes.REGULAR));
        }
        this.currentCitizenArmature = currentCitizenArmature.getArmature();
    }
    @Override
    public void poseTick(DynamicAnimation animation,
                         yesman.epicfight.api.animation.Pose pose,
                         float elapsedTime, float partialTick) {
        super.poseTick(animation, pose, elapsedTime, partialTick);

        if(EpicColoniesConfigCommon.DISABLE_EYES_FOLLOW.get())return;

        if (!pose.hasTransform("Eye_L") && !pose.hasTransform("Eye_R")) {
            return;
        }

        AbstractEntityCitizen citizen = this.getOriginal();
        float sideOffset = 0.0F;
        Player nearest = getNearestPlayer(citizen);

        if (nearest != null) {
            double d0 = nearest.getX() - citizen.getX();
            double d2 = nearest.getZ() - citizen.getZ();
            float wantedYRot = (float) (Mth.atan2(d2, d0) * (180D / Math.PI)) - 90.0F;

            float headYaw = Mth.rotLerp(partialTick, citizen.yHeadRotO, citizen.yHeadRot);
            float relativeYaw = Mth.wrapDegrees(wantedYRot - headYaw);
            float absRelativeYaw = Math.abs(relativeYaw);

            // field-of-view gate: fades to 0 as the player approaches MAX_TRACKING_ANGLE_DEG,
            // independent of how the eyes are clamped/normalized below
            float angleFade = Mth.clamp((MAX_TRACKING_ANGLE_DEG - absRelativeYaw) / ANGLE_FADE_DEG, 0.0F, 1.0F);

            float clamped = Mth.clamp(relativeYaw, -EYE_ANGLE_SENSITIVITY_DEG, EYE_ANGLE_SENSITIVITY_DEG);
            float t = clamped / EYE_ANGLE_SENSITIVITY_DEG;

            double dist = Math.sqrt(d0 * d0 + d2 * d2);
            float distFade = Mth.clamp((float) ((LOOK_RANGE - dist) / FADE_DISTANCE), 0.0F, 1.0F);

            sideOffset = t * MAX_EYE_OFFSET * distFade * angleFade;
        }

        Vec3f translation = new Vec3f(sideOffset, 0.0F, 0.0F);

        if (pose.hasTransform("Eye_R")) {
            pose.orElseEmpty("Eye_R").frontResult(JointTransform.translation(translation), OpenMatrix4f::mul);
        }
        if (pose.hasTransform("Eye_L")) {
            pose.orElseEmpty("Eye_L").frontResult(JointTransform.translation(translation), OpenMatrix4f::mul);
        }
    }

    public void manageHeadRotWithEyes(){
        if(EpicColoniesConfigCommon.DISABLE_EYES_FOLLOW.get())return;

        AbstractEntityCitizen citizen = this.getOriginal();
        Player nearest = citizen.level().getNearestPlayer(citizen, LOOK_RANGE);

        if (nearest != null) {
            double d0 = nearest.getX() - citizen.getX();
            double d2 = nearest.getZ() - citizen.getZ();
            float wantedYRot = (float) (Mth.atan2(d2, d0) * (180D / Math.PI)) - 90.0F;

            float relativeToHead = Mth.wrapDegrees(wantedYRot - citizen.yHeadRot);

            if (Math.abs(relativeToHead) > EYE_ANGLE_SENSITIVITY_DEG / 1.15F) {
                // eyes alone can't cover this angle - close the remaining gap with the head, gradually
                float overshoot = relativeToHead - Math.signum(relativeToHead) * EYE_ANGLE_SENSITIVITY_DEG;
                float step = Mth.clamp(overshoot, - HEAD_TURN_SPEED_DEG, HEAD_TURN_SPEED_DEG);
                citizen.yHeadRot = Mth.wrapDegrees(citizen.yHeadRot + step);
            }
        }
    }

    @Override
    public void preTick() {
        super.preTick();

        if(getNearestPlayer(this.getOriginal()) != null){
            getAnimator().playAnimation(eyeMoveAnim, 0F);
        }

        boolean clientSide = this.getOriginal().level().isClientSide();
        ICitizenDataView iCitizenDataView = clientSide ? this.getOriginal().getCitizenDataView() : null;
        ICitizenData iCitizenData = !clientSide ? this.getOriginal().getCitizenData() : null;

        if (iCitizenDataView != null) {
            if(iCitizenDataView.isChild()){
                getAnimator().playAnimation(facialAnim, 0F);
            }
        }
        if (iCitizenData != null) {
            if(iCitizenData.isChild()){
                getAnimator().playAnimation(facialAnim, 0F);
            }

            if (this.getTarget() != null && EpicColoniesConfigCommon.ARCHER_DAGGER_MELEE.get()) {
                double dist = this.getTarget().position().distanceTo(this.getOriginal().position());
                boolean canUseWeapon = !isWasUsingBow() && dist < 2.8 && this.getOriginal().getCitizenJobHandler() != null && this.getOriginal().getCitizenJobHandler().getColonyJob() instanceof JobRanger;



                ItemStack slot = this.getCitizenItemOfWeaponCategory(CapabilityItem.WeaponCategories.DAGGER);
                if (!slot.isEmpty() && canUseWeapon) {
                    this.setCloseRangeStance(canUseWeapon);
                    this.getOriginal().setItemInHand(InteractionHand.MAIN_HAND, slot);
                }
            }
        }

    }



    @Override
    public void onAddedToLevel() {
        super.onAddedToLevel();
        DEFAULT_BROW_ANIM = EpicColoniesAnimations.CITIZEN_FACIAL_DEFAULT;
        DEFAULT_EYES_ANIM = EpicColoniesAnimations.CITIZEN_EYES_MOVE;

        facialAnim = EpicColoniesAnimations.CITIZEN_FACIAL_DEFAULT;
        eyeMoveAnim = EpicColoniesAnimations.CITIZEN_EYES_MOVE;

        animator.playAnimation(facialAnim, 0F);
        animator.playAnimation(eyeMoveAnim, 0F);


        AbstractEntityCitizen citizen = this.getOriginal();


        if (this.getOriginal().level().isClientSide() && citizen.getCitizenDataView() == null) {
                CitizenMeshCache.Entry cached = CitizenMeshCache.get(citizen.getUUID());
                if (cached != null) {
                    this.getOriginal().setIsChild(cached.isChild());
                }
        }
        if (!this.getOriginal().level().isClientSide() && citizen.getCitizenData() == null) {
            CitizenMeshCache.Entry cached = CitizenMeshCache.get(citizen.getUUID());
            if (cached != null) {
                this.getOriginal().setIsChild(cached.isChild());
            }
        }
    }


    @Override
    public HumanoidArmature getArmature() {
        ICitizenData data = this.getOriginal().getCitizenData();
        ICitizenDataView dataView = this.getOriginal().level().isClientSide()
                ? this.getOriginal().getCitizenDataView()
                : null;

        HumanoidArmature childArmature = !this.getOriginal().isFemale() ? EpicColoniesArmatures.CHILD_MALE.get() : EpicColoniesArmatures.CHILD_FEMALE.get();


        if(data != null) {
            AssetAccessor<EpicColoniesMesh> finalChildMesh = getMeshFromTexture(this.getOriginal(), data.isChild());
            if(finalChildMesh != null){
                if(finalChildMesh == EpicColoniesMeshes.CHILD_FEMALE_BIG_EYES){
                    childArmature = EpicColoniesArmatures.CHILD_FEMALE_BIG_EYES.get();
                }
                else if(finalChildMesh == EpicColoniesMeshes.CHILD_FEMALE_LOWER_EYES){
                    childArmature = EpicColoniesArmatures.CHILD_FEMALE_LOWER_EYES.get();
                }
            }

            return !data.isChild() ? getCurrentCitizenArmature() : childArmature;
        }
        if(dataView != null){
            return !dataView.isChild() ? getCurrentCitizenArmature() : childArmature;
        }
        return getCurrentCitizenArmature();
    }
    public boolean isCitizenAsleep(){
        return this.getOriginal().isSleeping() || this.original.getCitizenSleepHandler().isAsleep() || citizenPatchData.isAsleep || this.citizenPatchData.currentOptionalMotion == EpicColoniesLivingMotions.SIT_SLEEP;
    }

    public void tickFacialAnim(){
        if(isCitizenAsleep())
            this.facialAnim = EpicColoniesAnimations.CITIZEN_EYES_CLOSED;
        else {
            AnimationManager.AnimationAccessor<? extends StaticAnimation> newFacialAnim = getFacialBrowAnimation();

            if(facialAnim != newFacialAnim){
                this.facialAnim = newFacialAnim;
            }
        }
    }

    private void onCitizenTick(){
        tickFacialAnim();
        setSleepDir();


        if(!this.isLogicalClient()) {
            handleHeldItem();
            tickCurrentOptionalMotion();
            if (citizenPatchData.currentOptionalCompositeMotion != null) {
                citizenPatchData.prevOptionalCompositeMotion = citizenPatchData.currentOptionalCompositeMotion;
            }
            if (citizenPatchData.currentOptionalMotion != null) {
                citizenPatchData.prevOptionalMotion = citizenPatchData.currentOptionalMotion;
            }
        }
    }

    public AnimationManager.AnimationAccessor<? extends StaticAnimation> getFacialBrowAnimation() {
        AbstractEntityCitizen citizen = this.getOriginal();
        ICitizenDataView citizenDataView = citizen.level().isClientSide() ? citizen.getCitizenDataView() : null;
        ICitizenData citizenData = !citizen.level().isClientSide() ? citizen.getCitizenData() : null;
        double happiness = 5.0;

        if(EpicColoniesConfigCommon.DISABLE_HAPPINESS_FACIAL_FEATURES.get())return FacialEmotionExpressions.getAnimationFromHappiness(happiness);

        if(citizenDataView != null && citizen.level().isClientSide()){
            if(citizenDataView.isChild()) return DEFAULT_BROW_ANIM;
           happiness = citizenDataView.getHappiness();
        }
        if(citizen.getCitizenColonyHandler() == null || citizen.getCitizenColonyHandler().getColony() == null) return facialAnim;
        IColony colony = citizen.getCitizenColonyHandler().getColony();
        if(citizenData != null){
            if(citizenData.isChild()) return DEFAULT_BROW_ANIM;
            happiness = citizenData.getCitizenHappinessHandler().getHappiness(colony, citizenData);
        }


        return FacialEmotionExpressions.getAnimationFromHappiness(happiness);
    }

    public void handleHeldItem(){
        ItemStack mainStack = this.getOriginal().getMainHandItem();
        CapabilityItem fromCap = EpicFightCapabilities.getItemStackCapability(mainStack);
        if(this.getOriginal().equipmentHasChanged(mainStack, lastHeldItem)){
            CapabilityItem toCap = EpicFightCapabilities.getItemStackCapability(lastHeldItem);
            updateHeldItem(fromCap, toCap, lastHeldItem, mainStack, InteractionHand.MAIN_HAND);
            lastHeldItem = mainStack;
        }

    }


    @Override
    public void preTickServer() {
        onCitizenTick();
        manageHeadRotWithEyes();
        super.preTickServer();
        this.guard.serverTick();
    }

    protected void setSleepDir(){
        Direction bedDir = this.getOriginal().getBedOrientation();
        if (citizenPatchData.currentOptionalMotion == LivingMotions.SLEEP && bedDir != null) {
            float bedRot = Mth.wrapDegrees(bedDir.toYRot() + 180.0F);
            AbstractEntityCitizen c = this.getOriginal();
            c.setYRot(bedRot);
            c.yBodyRot = bedRot;
            c.yBodyRotO = bedRot;
            c.yHeadRot = bedRot;
            c.yHeadRotO = bedRot;
        }
    }



    public void tickCurrentOptionalMotion() {
        AbstractEntityCitizen citizen = this.getOriginal();
        IState state = citizen instanceof EntityCitizen entityCitizen ? entityCitizen.getCitizenAI().getState() : citizen.getEntityStateController().getState();
        IJob iJob = citizen.getCitizenJobHandler().getColonyJob();

        IState workerState = iJob != null ? iJob.getWorkerAI().getState() : null;
        AnimationPlayer animPlayer = animator.getPlayerFor(null);
        LivingMotion motion = null;
        LivingMotion compositeMotion = null;

        if (this.getOriginal().onClimbable() && !actuallyOnGround())
            motion = LivingMotions.CLIMB;
        else if (((LivingEntityAccessor)(LivingEntity)citizen).isJumping()) {
            if(!didJump) {
                motion = LivingMotions.JUMP;
                didJump = true;
            }
        }
        else if (citizen.getVehicle() instanceof SittingEntity) {
            motion = LivingMotions.SIT;
        }
        else if (citizen.getPose() == Pose.SLEEPING) {
            motion = LivingMotions.SLEEP;
        }

        if(isMoving()) {
            if (citizen.isCrouching()) {
                motion = LivingMotions.SNEAK;
            }
            if(animPlayer != null)
                animPlayer.setReversed(getCurrentForwardSpeed() < (double)0.0F);
        }
        else {
            if(animPlayer != null)
                animPlayer.setReversed(false);

            if (this.getOriginal().isCrouching()) {
                motion = LivingMotions.KNEEL;
            }
        }

        if (state == EntityAIEatTask.EatingState.EAT) {
            compositeMotion = LivingMotions.EAT;
        }
        if((citizen.isUsingItem()) && !(citizen.getMainHandItem().getItem() instanceof ProjectileWeaponItem)){
            compositeMotion = EpicColoniesLivingMotions.USE;
        }
        if(iJob != null) {
            if (iJob instanceof AbstractEntityAIStructure<?, ?> structure) {
                Tuple<StructurePlacer, BuildingStructureHandler<?, ?>> structurePlacer = ((AbstractEntityAiStructureAccessor) structure).getStructurePlacer();
                if (structurePlacer.getB() != null) {
                    if (structurePlacer.getB().getStage() == BuildingProgressStage.BUILD_SOLID) {
                        compositeMotion = EpicColoniesLivingMotions.PLACE;
                    }
                }
            }
        }
        if(workerState != null) {
            tickStuckTaskCounter(iJob, workerState);
            Pair<LivingMotion, Boolean> motionPair = isStuckOn(iJob, workerState)
                    ? null
                    : EpicColoniesLivingMotions.getLivingMotionFromAiState(workerState);
            if(motionPair != null){
                if(motionPair.getSecond())
                    compositeMotion = motionPair.getFirst();
                else motion = motionPair.getFirst();
            }
        }

        if(citizenPatchData.currentOptionalCompositeMotion == resetMotion){
            citizenPatchData.currentOptionalCompositeMotion = null;
            resetMotion = null;
        }
        LivingMotion guardMotion = this.guard.getCompositeMotion();
        if (guardMotion != null) compositeMotion = guardMotion; // overrides EAT / USE / work motions while guarding

        citizenPatchData.isAsleep = citizen.getCitizenSleepHandler().isAsleep();

        citizenPatchData.currentOptionalMotion = motion;
        citizenPatchData.currentOptionalCompositeMotion = compositeMotion;

        EpicColoniesPacketHandler.sendToAll(new ClientCitizenSyncPacket(citizen.getId(), this.getOriginal().getUUID(), citizenPatchData));
        //debugLogNearestPlayer("Logging Optional Motion Set: " + citizenPatchData.currentOptionalMotion);
        if(didJump && citizen.onGround()){
            didJump = false;
        }
    }


    public void tickStuckTaskCounter(IJob<?> iJob, IState state) {
        IState workerState = iJob != null ? iJob.getWorkerAI().getState() : null;
        if (workerState instanceof AIWorkerState currentState && currentState == state) {
            int counter = taskCounterMap.getOrDefault(currentState, 0);
            taskCounterMap.put(currentState, counter + 1); // let it keep climbing, don't cap/remove
        } else {
            taskCounterMap.remove(state); // only clear when state actually changes
        }
    }

    public boolean isStuckOn(IJob<?> iJob, IState state) {
        if (state != AIWorkerState.MINE_BLOCK) {
            return false;
        }
        if (!(iJob.getWorkerAI() instanceof IDoMiningHeartbeat heartbeat)) {
            return false;
        }
        long lastHeartbeat = heartbeat.epicColonies$getLastDoMiningTick();
        if (lastHeartbeat == Long.MIN_VALUE) return false; // never run yet, don't false-positive

        long now = getOriginal().level().getGameTime();
        return (now - lastHeartbeat) >= EpicColoniesConfigCommon.MINE_COUNTER.get() || heartbeat.epicColonies_Versions$getMiningBlock() == null;
    }

    protected boolean isMoving() {
        return Math.abs(this.getOriginal().xxa) > (double)0.01F || Math.abs(this.getOriginal().zza) > (double)0.01F;
    }

    public void playCompositeOnLayer(AnimationManager.AnimationAccessor<? extends StaticAnimation> anim) {
        if (anim == null) return;
        AnimationPlayer animPlayer = this.getClientAnimator().getCompositeLayer(anim.get().getPriority()).animationPlayer;
        var playing = animPlayer.getAnimation();

        if (playing == null || playing.get().getRealAnimation().get() != anim.get()) {
            animator.playAnimationInstantly(anim);
        }
    }
    public void stopCompositeOnLayer(AnimationManager.AnimationAccessor<? extends StaticAnimation> anim, Layer.Priority layerPriority){
        AnimationPlayer animPlayer = this.getClientAnimator().getCompositeLayer(layerPriority).animationPlayer;

        if(animPlayer.getAnimation() != null || animPlayer.getAnimation().get() == anim.get()){
            animator.stopPlaying(anim);
        }
    }
    @Override
    public boolean shouldCancelVanillaTargeting() {
        IJob<?> iJob = this.getOriginal().getCitizenJobHandler() != null && this.getOriginal().getCitizenJobHandler().getColonyJob() != null ? this.getOriginal().getCitizenJobHandler().getColonyJob() : null;
        if(EpicColonies.isClassPresent("com.minecolonies.core.colony.jobs.JobDruid"))
            if(iJob instanceof com.minecolonies.core.colony.jobs.JobDruid)
                return true;
        if(EpicColonies.isClassPresent("com.minecolonies.core.colony.jobs.guard.JobDruid"))
            if(iJob instanceof com.minecolonies.core.colony.jobs.guard.JobDruid)
                return true;

        return super.shouldCancelVanillaTargeting();
    }

    public void playCompositeOptionalAnimation(){
        if (citizenPatchData.currentOptionalCompositeMotion != null) {
            AssetAccessor<? extends StaticAnimation> anim =
                    this.getClientAnimator().getLivingAnimation(citizenPatchData.currentOptionalCompositeMotion, null);
            if(anim == null){
                anim = this.getClientAnimator().getCompositeLivingMotion(citizenPatchData.currentOptionalCompositeMotion);
            }

            if (anim != null) {
                Layer compositeLayer = this.getClientAnimator().getCompositeLayer(anim.get().getPriority());
                AnimationPlayer animPlayer = compositeLayer.animationPlayer;
                StaticAnimation playingAnim = animPlayer.getAnimation().get().getRealAnimation().get();
                StaticAnimation checkingAnim = anim.get().getRealAnimation().get();


                if(animPlayer.getAnimation() == null || playingAnim != checkingAnim) {
                    getAnimator().playAnimation(anim, 0.18F);

                    compositeAnimPlayCounter = MAX_COMPOSITE_PLAY_COUNTER;
                }
            }
        } else {
            AssetAccessor<? extends StaticAnimation> anim =
                    this.getClientAnimator().getCompositeLivingMotion(citizenPatchData.prevOptionalCompositeMotion);
            if (anim != null) {
                AnimationPlayer animPlayer = this.getClientAnimator().getCompositeLayer(anim.get().getPriority()).animationPlayer;
                if (animPlayer.getAnimation() != null && animPlayer.getAnimation().get() == anim.get()) {
                    getAnimator().stopPlaying(anim);
                }
            }
        }
        if(compositeAnimPlayCounter > 0){
            compositeAnimPlayCounter--;
        }
    }
    /**
     * MineColonies' guard retreat ("flee on low health") switches the worker AI to GUARD_FLEE, walks to the hut,
     * then sits in GUARD_REGEN until healed - but it never clears the target. Epic Fight's goals only look at
     * the target, so without this they keep chasing/attacking and override the retreat path.
     * GUARD_REGEN goes back to ATTACKING by itself if the target comes within 10 blocks, so the goals resume then.
     */
    @Override
    public boolean shouldSuppressCombatGoals() {
        AbstractEntityCitizen citizen = this.getOriginal();

        // civilians running away (EntityAICitizenAvoidEntity)
        if (citizen.getEntityStateController() != null
                && citizen.getEntityStateController().getState() == EntityAICitizenAvoidEntity.FleeStates.RUNNING)
            return true;

        if (citizen.getCitizenJobHandler() == null) return false;
        IJob<?> job = citizen.getCitizenJobHandler().getColonyJob();
        if (job == null || job.getWorkerAI() == null) return false;

        IState workerState = job.getWorkerAI().getState();
        return workerState == AIWorkerState.GUARD_FLEE || workerState == AIWorkerState.GUARD_REGEN;
    }

    // =========================================================================================================
    //  MineColonies combat research
    // =========================================================================================================

    /**
     * Shield guard  -> "Avoidance" (shieldusageunlock), same research MineColonies uses for knight shields.
     * Weapon guard  -> "Squire Training" (blockattacksmultiplier), or "Avoidance" if the config says so.
     */
    @Override
    public boolean canUseGuardType(CitizenGuardHandler.GuardType type) {
        AbstractEntityCitizen citizen = this.getOriginal();
        return switch (type) {
            case SHIELD -> CitizenResearch.isUnlocked(citizen, ResearchConstants.SHIELD_USAGE);
            case WEAPON -> CitizenResearch.isUnlocked(citizen,
                    EpicColoniesConfigCommon.WEAPON_GUARD_NEEDS_SQUIRE_TRAINING.get() ? ResearchConstants.BLOCK_ATTACKS : ResearchConstants.SHIELD_USAGE);
            case NONE -> true;
        };
    }
    /** Scales with the block-attacks line: Squire Training 0.05 -> Captain of the Guard 0.5. */
    @Override
    public float getGuardWeight(float baseWeight) {
        double blockStrength = CitizenResearch.getStrength(this.getOriginal(), ResearchConstants.BLOCK_ATTACKS);
        return (float) (baseWeight * (1.0D + blockStrength * EpicColoniesConfigCommon.GUARD_WEIGHT_RESEARCH_SCALE.get()));
    }

    /** The entity being hit by the current Epic Fight attack phase, so the crit particles land on the right mob. */
    @Nullable
    private Entity currentAttackTarget;

    @Override
    public AttackResult attack(EpicFightDamageSource damageSource, Entity target, InteractionHand hand) {
        this.currentAttackTarget = target;
        try {
            return super.attack(damageSource, target, hand);
        } finally {
            this.currentAttackTarget = null;
        }
    }

    /**
     * Epic Fight calls this from its LivingHurtEvent handler for every hit this citizen causes, before the
     * animation's damage multipliers are applied. It replaces what KnightCombatAI#getAttackDamage would have added,
     * which never runs because MixinAttackMoveAi skips doAttack for Epic Fight citizens:
     * <ul>
     *   <li>Knights: + meleedamageaddition (Quick Draw +0.5 ... Savage Strike +4)</li>
     *   <li>Knights and rangers (dagger melee): guardcrit (Accuracy) roll, x1.5 like MineColonies</li>
     * </ul>
     * Ranger arrows already get their crit in RangerCombatAI#calculateDamage, so this only touches Epic Fight melee
     * swings: {@code epicFightDamageSource} is only set while MobPatch#attack is running.
     */
    @Override
    public float getModifiedBaseDamage(float baseDamage) {
        float damage = super.getModifiedBaseDamage(baseDamage);
        if (this.isLogicalClient() || this.epicFightDamageSource == null) return damage;

        AbstractEntityCitizen citizen = this.getOriginal();
        IJob<?> job = CitizenResearch.getJob(citizen);
        if (!(job instanceof AbstractJobGuard<?>)) return damage;

        if(EpicColonies.isClassPresent("import com.minecolonies.core.colony.jobs.JobKnight")) {
            if (job instanceof com.minecolonies.core.colony.jobs.JobKnight) {
                damage += (float) CitizenResearch.getStrength(citizen, ResearchConstants.MELEE_DAMAGE);
            }
        }
        if(EpicColonies.isClassPresent("com.minecolonies.core.colony.jobs.guard.JobKnight")) {
            if (job instanceof com.minecolonies.core.colony.jobs.guard.JobKnight) {
                damage += (float) CitizenResearch.getStrength(citizen, ResearchConstants.MELEE_DAMAGE);
            }
        }


        // Same roll as MineColonies: crit when rand > 1 / (1 + strength), i.e. 0.2 -> ~17%, 0.5 -> ~33%
        double critStrength = CitizenResearch.getStrength(citizen, ResearchConstants.GUARD_CRIT);
        if (critStrength > 0.0D && citizen.getRandom().nextDouble() > 1.0D / (1.0D + critStrength)) {
            damage *= 1.5F;
            if (this.currentAttackTarget != null && citizen.level() instanceof ServerLevel serverLevel) {
                serverLevel.getChunkSource().broadcastAndSend(this.currentAttackTarget,
                        new ClientboundAnimatePacket(this.currentAttackTarget, ClientboundAnimatePacket.CRITICAL_HIT));
            }
        }

        return damage;
    }

    @Override
    public boolean shouldRun() {
        return this.getTarget() != null || this.getOriginal().getEntityStateController().getState() == EntityAICitizenAvoidEntity.FleeStates.RUNNING;
    }

    @Override
    public void preTickClient() {
        super.preTickClient();
        onCitizenTick();

        playCompositeOnLayer(facialAnim);
        playCompositeOnLayer(eyeMoveAnim);

        playCompositeOptionalAnimation();

        LivingMotion currentComposite = citizenPatchData.currentOptionalCompositeMotion;
        if (currentComposite != lastClientCompositeMotion) {   // edge-triggered: once per change, not every tick
            getClientAnimator().resetCompositeMotion();
            lastClientCompositeMotion = currentComposite;
        }

        tryStopAnim(LivingMotions.CLIMB);
        tryStopAnim(LivingMotions.DIGGING);
        tryStopAnim(LivingMotions.SIT);
    }

    private void tryStopAnim(LivingMotion motion) {
        AssetAccessor<? extends StaticAnimation> anim = animator.getLivingAnimation(motion, null);
        boolean isComposite = false;
        if (anim == null) {
            anim = this.getClientAnimator().getCompositeLivingMotion(motion);
            isComposite = true;
        }
        if (anim != null) {
            AnimationPlayer animPlayer = getClientAnimator().getPlayerFor(anim);
            if (animPlayer != null) {
                AssetAccessor<? extends DynamicAnimation> dynamicAnim = animPlayer.getAnimation();
                if (dynamicAnim != null && dynamicAnim.get() == anim.get()) {
                    LivingMotion tracked = isComposite
                            ? citizenPatchData.currentOptionalCompositeMotion
                            : citizenPatchData.currentOptionalMotion;
                    if (tracked != motion) {
                        animator.stopPlaying(anim.get().getAccessor()); // skip stopCompositeOnLayer's priority-guessing entirely
                    }
                }
            }
        }
    }
}