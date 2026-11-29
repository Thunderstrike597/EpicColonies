package net.kenji.epic_colonies.api.interfaces;

import org.jetbrains.annotations.Nullable;
import yesman.epicfight.world.capabilities.entitypatch.MobPatch;

import java.util.function.ToDoubleFunction;

/**
 * Mixed into Epic Fight's {@code CombatBehaviors.BehaviorSeries.Builder} and {@code BehaviorSeries}.
 * <p>
 * Epic Fight bakes a series' weight into a final float when the behaviours are built. A weight function set here
 * replaces that value, and is evaluated every time {@code CombatBehaviors} picks a new series, for the mob that
 * is choosing. Returning 0 or less makes the series unselectable for that pick.
 * <p>
 * Use {@code CombatBehaviourBase.withDynamicWeight(...)} rather than casting by hand.
 */
public interface IDynamicBehaviorWeight {
    void epicColonies$setWeightFunction(@Nullable ToDoubleFunction<MobPatch<?>> weightFunction);

    @Nullable
    ToDoubleFunction<MobPatch<?>> epicColonies$getWeightFunction();

    /** Only on BehaviorSeries: the weight to use right now (the function if set, otherwise the built weight). */
    interface Series extends IDynamicBehaviorWeight {
        float epicColonies$resolveWeight(MobPatch<?> mobpatch);
    }
}
