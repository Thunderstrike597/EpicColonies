package net.kenji.epic_colonies.mixins;

import net.kenji.epic_colonies.api.interfaces.IDynamicBehaviorWeight;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import yesman.epicfight.world.capabilities.entitypatch.MobPatch;
import yesman.epicfight.world.entity.ai.goal.CombatBehaviors;

import java.util.function.ToDoubleFunction;

/** Lets a BehaviorSeries builder carry a live weight function (see {@link IDynamicBehaviorWeight}). */
@Mixin(value = CombatBehaviors.BehaviorSeries.Builder.class, remap = false)
public abstract class MixinBehaviorSeriesBuilder implements IDynamicBehaviorWeight {

    @Unique
    @Nullable
    private ToDoubleFunction<MobPatch<?>> epicColonies$weightFunction;

    @Override
    public void epicColonies$setWeightFunction(@Nullable ToDoubleFunction<MobPatch<?>> weightFunction) {
        this.epicColonies$weightFunction = weightFunction;
    }

    @Override
    @Nullable
    public ToDoubleFunction<MobPatch<?>> epicColonies$getWeightFunction() {
        return this.epicColonies$weightFunction;
    }
}
