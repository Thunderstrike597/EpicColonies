package net.kenji.epic_colonies.mixins;

import com.minecolonies.api.entity.citizen.AbstractEntityCitizen;
import com.minecolonies.core.entity.ai.workers.AbstractEntityAIBasic;
import com.minecolonies.core.util.citizenutils.CitizenItemUtils;
import net.kenji.epic_colonies.api.interfaces.IDoMiningHeartbeat;
import net.kenji.epic_colonies.gameasset.EpicColoniesAnimations;
import net.kenji.epic_colonies.gameasset.patch.base.AbstractExpressiveHumanoidPatch;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;

/**
 * Universal mining heartbeat for every worker AI (builder, miner, lumberjack, ...).
 *
 * mineBlock() doesn't run every tick: its first call sets a delay equal to the full block
 * break time, and the worker's normal state targets don't tick at all until that delay runs out.
 * While waiting, AbstractEntityAIBasic#waitingForSomething runs every tick and calls
 * CitizenItemUtils.hitBlockWithToolInHand(worker, pos) as long as the citizen is within
 * 4 blocks of the block it's breaking (that's what makes the crack particles/sounds).
 *
 * So hooking that call gives a heartbeat that fires every tick for the whole time a block is being
 * broken, and only once the citizen is actually at the block (not while walking to it).
 */
@Mixin(value = AbstractEntityAIBasic.class, remap = false)
public abstract class MixinAbstractEntityAIBasic implements IDoMiningHeartbeat {

    @Unique
    private long epicColonies$lastBlockHitTick = Long.MIN_VALUE;

    @Unique
    private BlockPos epicColonies$lastHitPos = null;

    @Redirect(
            method = "waitingForSomething",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/minecolonies/core/util/citizenutils/CitizenItemUtils;hitBlockWithToolInHand(Lcom/minecolonies/api/entity/citizen/AbstractEntityCitizen;Lnet/minecraft/core/BlockPos;)V"
            )
    )
    private void epicColonies$markBlockHit(AbstractEntityCitizen worker, BlockPos pos) {
        CitizenItemUtils.hitBlockWithToolInHand(worker, pos);
        epicColonies$lastBlockHitTick = worker.level().getGameTime();
        epicColonies$lastHitPos = pos;
    }

    @Override
    public long epicColonies$getLastDoMiningTick() {
        return epicColonies$lastBlockHitTick;
    }

    @Override
    public BlockPos epicColonies_Versions$getMiningBlock() {
        return epicColonies$lastHitPos;
    }
}