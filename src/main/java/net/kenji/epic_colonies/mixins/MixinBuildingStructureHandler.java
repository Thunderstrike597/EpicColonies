package net.kenji.epic_colonies.mixins;

import com.minecolonies.core.entity.ai.workers.AbstractEntityAIStructure;
import com.minecolonies.core.entity.ai.workers.util.BuildingStructureHandler;
import net.kenji.epic_colonies.gameasset.EpicColoniesAnimations;
import net.kenji.epic_colonies.gameasset.patch.CitizenEntityPatch;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;

import java.util.List;

/**
 * Builder-specific placement hook (also used by the miner's node blueprints).
 *
 * StructurePlacer calls handler.triggerSuccess(...) right after a placement handler has
 * placed a block, and triggerEntitySuccess(...) after it spawns a blueprint entity
 * (item frame, armor stand, painting, ...). It's MineColonies' own "block placed" callback:
 * this is where the builder gets its XP and the "blocks placed" stat.
 *
 * Neither is called when the block in the world already matches the blueprint, or for
 * removal, water removal, clearing or the end of a stage.
 */
@Mixin(value = BuildingStructureHandler.class, remap = false)
public abstract class MixinBuildingStructureHandler {

    @Shadow
    @Final
    private AbstractEntityAIStructure<?, ?> structureAI;

    @Inject(method = "triggerSuccess", at = @At("HEAD"))
    private void epicColonies$onBlockPlaced(BlockPos localPos, List<ItemStack> requiredItems, boolean placement, CallbackInfo ci) {
        epicColonies$playPlaceAnim();
    }

    @Inject(method = "triggerEntitySuccess", at = @At("HEAD"))
    private void epicColonies$onEntityPlaced(BlockPos localPos, List<ItemStack> requiredItems, boolean placement, CallbackInfo ci) {
        epicColonies$playPlaceAnim();
    }

    @Unique
    private void epicColonies$playPlaceAnim() {
        if (structureAI == null || structureAI.getWorker() == null) return;

        CitizenEntityPatch<?> patch = EpicFightCapabilities.getEntityPatch(structureAI.getWorker(), CitizenEntityPatch.class);
        if (patch != null) {
            patch.playAnimationSynchronized(EpicColoniesAnimations.CITIZEN_USE, 0.1F);
        }
    }
}