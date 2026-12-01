package net.kenji.epic_colonies.mixins;

import com.minecolonies.api.entity.citizen.AbstractEntityCitizen;
import com.minecolonies.core.entity.ai.workers.AbstractAISkeleton;
import net.kenji.epic_colonies.api.helpers.CitizenActionContext;
import net.kenji.epic_colonies.gameasset.EpicColoniesAnimations;
import net.kenji.epic_colonies.gameasset.patch.CitizenEntityPatch;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;

/**
 * AbstractAISkeleton#tick is the single entry point for every worker AI (builder, miner,
 * lumberjack, farmer, guards, ...). Everything a worker does to the world happens inside it,
 * including the "waiting for delay" ticks and Structurize blueprint placement.
 *
 * Mark the citizen as the acting entity for the duration of the tick, and play the place
 * animation once at the end if any block was placed during it.
 */
@Mixin(value = AbstractAISkeleton.class, remap = false)
public abstract class MixinAbstractAISkeleton {

    @Shadow
    @Final
    protected AbstractEntityCitizen worker;

    @Inject(method = "tick", at = @At("HEAD"))
    private void epicColonies$beginCitizenAction(CallbackInfo ci) {
        CitizenActionContext.begin(this.worker);
    }

    @Inject(method = "tick", at = @At("RETURN"))
    private void epicColonies$endCitizenAction(CallbackInfo ci) {
        BlockPos placedPos = CitizenActionContext.end();
        if (placedPos == null || this.worker == null) return;

        CitizenEntityPatch<?> patch = EpicFightCapabilities.getEntityPatch(this.worker, CitizenEntityPatch.class);
        if (patch != null) {
            patch.playAnimationSynchronized(EpicColoniesAnimations.CITIZEN_USE, 0.1F);
        }
    }
}