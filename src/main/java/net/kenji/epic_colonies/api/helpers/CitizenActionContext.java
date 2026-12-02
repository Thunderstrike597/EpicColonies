package net.kenji.epic_colonies.api.helpers;

import com.minecolonies.api.entity.citizen.AbstractEntityCitizen;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

/**
 * Tracks "which citizen's worker AI is ticking right now" so a vanilla Level.setBlock hook
 * can tell that a block change was made by a citizen.
 *
 * begin()/end() are called around AbstractAISkeleton#tick (see MixinAbstractAISkeleton),
 * enterSetBlock()/exitSetBlock() around Level#setBlock (see MixinLevelCitizenPlacement).
 */
public final class CitizenActionContext {

    private static final ThreadLocal<Context> CURRENT = new ThreadLocal<>();

    private CitizenActionContext() {}

    private static final class Context {
        final AbstractEntityCitizen citizen;
        int setBlockDepth = 0;
        BlockPos placedPos = null;

        Context(AbstractEntityCitizen citizen) {
            this.citizen = citizen;
        }
    }

    public static void begin(AbstractEntityCitizen citizen) {
        CURRENT.set(new Context(citizen));
    }

    /**
     * Ends the current AI tick.
     * @return the last block position the citizen placed during this tick, or null if none.
     */
    @Nullable
    public static BlockPos end() {
        Context ctx = CURRENT.get();
        CURRENT.remove();
        return ctx != null ? ctx.placedPos : null;
    }

    @Nullable
    public static AbstractEntityCitizen currentCitizen() {
        Context ctx = CURRENT.get();
        return ctx != null ? ctx.citizen : null;
    }

    public static void enterSetBlock() {
        Context ctx = CURRENT.get();
        if (ctx != null) ctx.setBlockDepth++;
    }

    public static void exitSetBlock(BlockPos pos, BlockState newState, boolean success) {
        Context ctx = CURRENT.get();
        if (ctx == null) return;

        ctx.setBlockDepth--;

        // Only count the outermost setBlock: nested calls are neighbour updates / the
        // other half of a door or bed, not separate placements by the citizen.
        if (ctx.setBlockDepth != 0 || !success) return;

        // Air = breaking/clearing, liquid = what's left after breaking a waterlogged block.
        if (newState.isAir() || newState.getBlock() instanceof LiquidBlock) return;

        ctx.placedPos = pos.immutable();
    }
    public static void markPlaced(BlockPos pos) {
        Context ctx = CURRENT.get();
        if (ctx != null) ctx.placedPos = pos.immutable();
    }
}