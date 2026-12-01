package net.kenji.epic_colonies.mixins;

import com.minecolonies.api.entity.citizen.AbstractEntityCitizen;
import com.minecolonies.core.util.citizenutils.CitizenItemUtils;
import net.kenji.epic_colonies.gameasset.EpicColoniesAnimations;
import net.kenji.epic_colonies.gameasset.patch.base.AbstractExpressiveHumanoidPatch;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;

@Mixin(value = CitizenItemUtils.class, remap = false)
public class MixinCitizenItemUtils {


    @Inject(method = "breakBlockWithToolInHand*", at = @At("HEAD"))
    private static void playBreakBlockAnim(AbstractEntityCitizen citizen, BlockPos blockPos, CallbackInfo ci){
        AbstractExpressiveHumanoidPatch<?> patch = EpicFightCapabilities.getEntityPatch(citizen, AbstractExpressiveHumanoidPatch.class);
        if(patch == null)return;
        if(patch.getAnimator() != null) {
            if(patch.getAnimator().getPlayerFor(null) == null)
                patch.playAnimationSynchronized(EpicColoniesAnimations.CITIZEN_DIG, 0.05F);
            if(patch.getAnimator().getPlayerFor(null) != null){
                if(patch.getAnimator().getPlayerFor(null).getAnimation() != null && patch.getAnimator().getPlayerFor(null).getAnimation().get() != EpicColoniesAnimations.CITIZEN_DIG.get()){
                    patch.playAnimationSynchronized(EpicColoniesAnimations.CITIZEN_DIG, 0.05F);
                }
            }
        }
    }
    @Inject(method = "hitBlockWithToolInHand(Lcom/minecolonies/api/entity/citizen/AbstractEntityCitizen;Lnet/minecraft/core/BlockPos;)V", at = @At("HEAD"))
    private static void playHitBlockAnim$1(AbstractEntityCitizen citizen, BlockPos blockPos, CallbackInfo ci){
        AbstractExpressiveHumanoidPatch<?> patch = EpicFightCapabilities.getEntityPatch(citizen, AbstractExpressiveHumanoidPatch.class);
        if(patch == null)return;
        if(patch.getAnimator() != null) {
            if(patch.getAnimator().getPlayerFor(null) == null)
                patch.playAnimationSynchronized(EpicColoniesAnimations.CITIZEN_DIG, 0.05F);
            if(patch.getAnimator().getPlayerFor(null) != null){
                if(patch.getAnimator().getPlayerFor(null).getAnimation() != null && patch.getAnimator().getPlayerFor(null).getAnimation().get() != EpicColoniesAnimations.CITIZEN_DIG.get()){
                    patch.playAnimationSynchronized(EpicColoniesAnimations.CITIZEN_DIG, 0.05F);
                }
            }
        }
    }
    @Inject(method = "hitBlockWithToolInHand(Lcom/minecolonies/api/entity/citizen/AbstractEntityCitizen;Lnet/minecraft/core/BlockPos;Z)V", at = @At("HEAD"))
    private static void playHitBlockAnim$2(AbstractEntityCitizen citizen, BlockPos blockPos, boolean breakBlock, CallbackInfo ci){
        AbstractExpressiveHumanoidPatch<?> patch = EpicFightCapabilities.getEntityPatch(citizen, AbstractExpressiveHumanoidPatch.class);
        if(patch == null)return;
        if(patch.getAnimator() != null) {
            if(patch.getAnimator().getPlayerFor(null) == null)
                patch.playAnimationSynchronized(EpicColoniesAnimations.CITIZEN_DIG, 0.05F);
            if(patch.getAnimator().getPlayerFor(null) != null){
                if(patch.getAnimator().getPlayerFor(null).getAnimation() != null && patch.getAnimator().getPlayerFor(null).getAnimation().get() != EpicColoniesAnimations.CITIZEN_DIG.get()){
                    patch.playAnimationSynchronized(EpicColoniesAnimations.CITIZEN_DIG, 0.05F);
                }
            }
        }
    }
}
