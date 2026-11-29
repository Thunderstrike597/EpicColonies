package net.kenji.epic_colonies.mixins;

import net.kenji.epic_colonies.api.interfaces.IDynamicBehaviorWeight;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yesman.epicfight.world.capabilities.entitypatch.MobPatch;
import yesman.epicfight.world.entity.ai.goal.CombatBehaviors;

import java.util.function.ToDoubleFunction;

/**
 * Copies the builder's weight function onto the built series, and hides the series from selection while the
 * function returns 0 or less (otherwise a lone zero-weight candidate would divide 0 by 0 in the weight rescale).
 */
@Mixin(value = CombatBehaviors.BehaviorSeries.class, remap = false)
public abstract class MixinBehaviorSeries implements IDynamicBehaviorWeight.Series {

    @Shadow
    @Final
    private float weight;

    @Unique
    @Nullable
    private ToDoubleFunction<MobPatch<?>> epicColonies$weightFunction;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void epicColonies$copyWeightFunction(CombatBehaviors.BehaviorSeries.Builder<?> builder, CallbackInfo ci) {
        this.epicColonies$weightFunction = ((IDynamicBehaviorWeight) builder).epicColonies$getWeightFunction();
    }

    @Inject(method = "canBeSelected", at = @At("HEAD"), cancellable = true)
    private void epicColonies$skipZeroWeight(MobPatch<?> mobpatch, CallbackInfoReturnable<Boolean> cir) {
        if (this.epicColonies$weightFunction != null && this.epicColonies$resolveWeight(mobpatch) <= 0.0F) {
            cir.setReturnValue(false);
        }
    }

    @Override
    public float epicColonies$resolveWeight(MobPatch<?> mobpatch) {
        ToDoubleFunction<MobPatch<?>> function = this.epicColonies$weightFunction;
        return function == null ? this.weight : (float) function.applyAsDouble(mobpatch);
    }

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
