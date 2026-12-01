package net.kenji.epic_colonies.mixins;

import com.minecolonies.api.util.WorldUtil;
import com.minecolonies.core.colony.buildings.workerbuildings.BuildingMiner;
import com.minecolonies.core.colony.jobs.JobMiner;
import com.minecolonies.core.entity.ai.workers.AbstractEntityAIStructureWithWorkOrder;
import com.minecolonies.core.entity.ai.workers.production.EntityAIStructureMiner;
import net.kenji.epic_colonies.api.interfaces.IDoMiningHeartbeat;
import net.kenji.epic_colonies.gameasset.EpicColoniesAnimations;
import net.kenji.epic_colonies.gameasset.patch.CitizenEntityPatch;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;

/**
 * Miner animations.
 *
 * Node structures (LOAD_STRUCTURE -> BUILDING_STEP) go through the inherited
 * AbstractEntityAIStructure#structureStep, so the builder mixin's executeStructureStep
 * redirect already plays CITIZEN_USE for those. This mixin covers what the miner does
 * on its own: mineBlock(...) calls (shaft, ladder, node mining, securing) and
 * setBlockFromInventory(...) placements (cobble, ladders, fill blocks).
 *
 * The mixin extends the target's superclass so protected members (world, worker,
 * blockToMine, getWorker()) are accessible without @Shadow — @Shadow can't see
 * fields/methods that are only declared in a superclass.
 */
@Mixin(value = EntityAIStructureMiner.class, remap = false)
public abstract class MixinEntityAIStructureMiner extends AbstractEntityAIStructureWithWorkOrder<JobMiner, BuildingMiner> implements IDoMiningHeartbeat {

    @Unique
    private long epicColonies$minerLastMiningTick = Long.MIN_VALUE;

    @Unique
    private BlockPos epicColonies$minerMiningPos = null;

    // Never called; only here so the class compiles against the superclass.
    protected MixinEntityAIStructureMiner(JobMiner job) {
        super(job);
    }

    /* ---------------- Mining ---------------- */

    /**
     * Every miner mining path calls this.mineBlock(blockToMine, safeStand) once per AI tick
     * while it is breaking a block. Grab the target pos and refresh the heartbeat,
     * then hand the pos back unchanged.
     */
    @ModifyArg(
            method = {"doMining", "doShaftMining", "advanceLadder", "repairLadder", "secureBlock"},
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/minecolonies/core/entity/ai/workers/production/EntityAIStructureMiner;mineBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;)Z"
            ),
            index = 0
    )
    private BlockPos epicColonies$markMinerMining(BlockPos pos) {
        epicColonies$minerMiningPos = pos;
        epicColonies$minerLastMiningTick = this.world.getGameTime();
        return pos;
    }

    /* ---------------- Placing ---------------- */

    /**
     * setBlockFromInventory(pos, block) just swings and delegates to the 3-arg overload,
     * so hooking the actual WorldUtil.setBlockState call there catches every placement once,
     * and only fires the animation when the block really got placed.
     */
    @Redirect(
            method = "setBlockFromInventory(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/Block;Lnet/minecraft/world/level/block/state/BlockState;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/minecolonies/api/util/WorldUtil;setBlockState(Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)Z"
            )
    )
    private boolean epicColonies$minerPlaceBlock(LevelAccessor level, BlockPos pos, BlockState state) {
        boolean placed = WorldUtil.setBlockState(level, pos, state);
        if (placed) {
            CitizenEntityPatch<?> patch = EpicFightCapabilities.getEntityPatch(this.getWorker(), CitizenEntityPatch.class);
            if (patch != null) {
                patch.playAnimationSynchronized(EpicColoniesAnimations.CITIZEN_USE, 0.1F);
            }
        }
        return placed;
    }

    /* ---------------- IDoMiningHeartbeat ---------------- */

    // AbstractEntityAIStructure already implements these via the builder mixin, but the miner
    // overrides doMining() so the builder's heartbeat never updates for miners. Override here.

    @Override
    public long epicColonies$getLastDoMiningTick() {
        return epicColonies$minerLastMiningTick;
    }

    @Override
    public BlockPos epicColonies_Versions$getMiningBlock() {
        return epicColonies$minerMiningPos != null ? epicColonies$minerMiningPos : this.blockToMine;
    }
}