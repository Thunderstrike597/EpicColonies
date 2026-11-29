package net.kenji.epic_colonies.api.helpers;

import com.minecolonies.api.colony.IColony;
import com.minecolonies.api.colony.jobs.IJob;
import com.minecolonies.api.entity.citizen.AbstractEntityCitizen;
import com.minecolonies.api.entity.citizen.citizenhandlers.ICitizenColonyHandler;
import com.minecolonies.api.entity.citizen.citizenhandlers.ICitizenJobHandler;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

/**
 * Reads MineColonies research effects for a citizen's colony.
 * <p>
 * Server only: on the client the research manager isn't populated, so everything here reads as 0 / locked.
 * The research strengths are whatever the effect JSON's level gives, e.g. for {@code blockattacksmultiplier}:
 * Squire Training 0.05, Knight Training 0.1, Captain Training 0.25, Captain of the Guard 0.5.
 * Unlock effects ({@code shieldusageunlock} etc.) read as 1.0 once researched.
 */
public final class CitizenResearch {
    private CitizenResearch() {}

    public static double getStrength(AbstractEntityCitizen citizen, ResourceLocation effect) {
        if (citizen == null || citizen.level().isClientSide()) return 0.0D;

        ICitizenColonyHandler colonyHandler = citizen.getCitizenColonyHandler();
        if (colonyHandler == null) return 0.0D;

        IColony colony = colonyHandler.getColony();
        if (colony == null || colony.getResearchManager() == null) return 0.0D;

        return colony.getResearchManager().getResearchEffects().getEffectStrength(effect);
    }

    public static boolean isUnlocked(AbstractEntityCitizen citizen, ResourceLocation effect) {
        return getStrength(citizen, effect) > 0.0D;
    }

    @Nullable
    public static IJob<?> getJob(AbstractEntityCitizen citizen) {
        ICitizenJobHandler jobHandler = citizen.getCitizenJobHandler();
        return jobHandler == null ? null : jobHandler.getColonyJob();
    }
}
