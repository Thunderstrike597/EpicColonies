package net.kenji.epic_colonies.mixins;

import net.kenji.epic_colonies.api.helpers.CitizenActionContext;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Every block change ends up in Level#setBlock(pos, state, flags, recursionLeft):
 * setBlockAndUpdate, WorldUtil.setBlockState, Structurize placement handlers, removeBlock, ...
 *
 * This only does anything while a citizen's worker AI is ticking (CitizenActionContext has a
 * citizen); everything else (random ticks, players, other mods) passes straight through.
 */
@Mixin(Level.class)
public abstract class MixinLevelCitizenPlacement {

    @Inject(
            method = "setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z",
            at = @At("HEAD"),
            remap = true
    )
    private void epicColonies$enterSetBlock(BlockPos pos, BlockState state, int flags, int recursionLeft,
                                            CallbackInfoReturnable<Boolean> cir) {
        CitizenActionContext.enterSetBlock();
    }

    @Inject(
            method = "setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z",
            at = @At("RETURN"),
            remap = true
    )
    private void epicColonies$exitSetBlock(BlockPos pos, BlockState state, int flags, int recursionLeft,
                                           CallbackInfoReturnable<Boolean> cir) {
        CitizenActionContext.exitSetBlock(pos, state, cir.getReturnValueZ());
    }
}