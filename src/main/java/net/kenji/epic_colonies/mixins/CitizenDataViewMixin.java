package net.kenji.epic_colonies.mixins;

import com.minecolonies.api.inventory.InventoryCitizen;
import com.minecolonies.core.colony.CitizenDataView;
import net.kenji.epic_colonies.cosmetic.ICosmeticArmorHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * CLIENT mixin. ICitizenDataView#getDisplayArmor is what MineColonies' own CitizenArmorLayer renders, and what
 * CitizenModel#displayHat checks to decide whether to draw the job hat. Your Epic Fight layer doesn't go through it,
 * so this only matters when citizens are drawn by MineColonies' vanilla-model renderer (e.g. Epic Fight's
 * vanilla-model toggle). It makes that path follow the same rules:
 *   hidden toggle on  -> nothing (so the job hat shows again, as with no helmet)
 *   cosmetic present  -> the cosmetic
 *   otherwise         -> MineColonies' normal logic (real armor / December santa hat)
 */
@Mixin(value = CitizenDataView.class, remap = false)
public abstract class CitizenDataViewMixin {

    @Shadow
    public abstract InventoryCitizen getInventory();

    @Inject(method = "getDisplayArmor", at = @At("HEAD"), cancellable = true)
    private void ec$applyCosmeticAndHidden(EquipmentSlot slot, CallbackInfoReturnable<ItemStack> cir) {
        if (!(getInventory() instanceof ICosmeticArmorHolder holder)) return;

        if (holder.ec$isArmorHidden(slot)) {
            cir.setReturnValue(ItemStack.EMPTY);
            return;
        }

        ItemStack cosmetic = holder.ec$getCosmeticArmorItemFromSlot(slot);
        if (!cosmetic.isEmpty()) {
            cir.setReturnValue(cosmetic);
        }
    }
}
