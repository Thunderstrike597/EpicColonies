package net.kenji.epic_colonies.mixins;

import net.kenji.epic_colonies.api.interfaces.IDynamicBehaviorWeight;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import yesman.epicfight.world.capabilities.entitypatch.MobPatch;
import yesman.epicfight.world.entity.ai.goal.CombatBehaviors;

/**
 * getRandomCombatBehaviorSeries reads {@code BehaviorSeries.weight} twice (weight sum + rescale). Both reads go
 * through the series' live weight instead, for the mob that owns this CombatBehaviors.
 * Series without a weight function return their normal built weight, so every other mob is unaffected.
 */
@Mixin(value = CombatBehaviors.class, remap = false)
public abstract class MixinCombatBehaviors {

    @Shadow
    @Final
    private MobPatch<?> mobpatch;

    @Redirect(
            method = "getRandomCombatBehaviorSeries",
            at = @At(
                    value = "FIELD",
                    opcode = Opcodes.GETFIELD,
                    target = "Lyesman/epicfight/world/entity/ai/goal/CombatBehaviors$BehaviorSeries;weight:F"
            )
    )
    private float epicColonies$readLiveWeight(CombatBehaviors.BehaviorSeries<?> series) {
        return ((IDynamicBehaviorWeight.Series) series).epicColonies$resolveWeight(this.mobpatch);
    }
}
