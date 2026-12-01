package net.kenji.epic_colonies.mixins;

import com.minecolonies.api.entity.other.AbstractFastMinecoloniesEntity;
import com.minecolonies.core.entity.ai.minimal.EntityAIInteractToggleAble;
import net.kenji.epic_colonies.gameasset.EpicColoniesAnimations;
import net.kenji.epic_colonies.gameasset.patch.CitizenEntityPatch;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;

/**
 * MineColonies' only real "citizen interacts with a block" code: the goal that opens doors,
 * fence gates and trapdoors on the citizen's path (and closes them behind it).
 *
 * toggleBlock(...)       -> opening (called from tick)
 * toggleBlockClosed(...) -> closing (called from tick and resetAll)
 *
 * tick() overrides vanilla Goal#tick, so the injector needs remap = true;
 * the @At target is a MineColonies method, so it needs remap = false.
 */
@Mixin(value = EntityAIInteractToggleAble.class, remap = false)
public abstract class MixinEntityAIInteractToggleAble {

    @Shadow
    protected AbstractFastMinecoloniesEntity entity;

    @Inject(
            method = "tick",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/minecolonies/core/entity/ai/minimal/EntityAIInteractToggleAble$ToggleAble;toggleBlock(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)V",
                    remap = false
            ),
            remap = true
    )
    private void epicColonies$onOpenToggleAble(CallbackInfo ci) {
        // entity can also be a visitor (AbstractFastMinecoloniesEntity), so don't assume a citizen.
        CitizenEntityPatch<?> patch = EpicFightCapabilities.getEntityPatch(this.entity, CitizenEntityPatch.class);
        if (patch != null) {
            // TODO: swap for an upper-body/composite "push door" anim, the citizen is walking here.
            patch.playAnimationSynchronized(EpicColoniesAnimations.CITIZEN_USE, 0.1F);
        }
    }
}