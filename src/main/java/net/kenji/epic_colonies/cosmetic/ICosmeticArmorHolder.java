package net.kenji.epic_colonies.cosmetic;

import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public interface ICosmeticArmorHolder {

    public NonNullList<ItemStack> ec$getCosmeticArmor();
    public ItemStack ec$getCosmeticArmorItemFromSlot(EquipmentSlot slot);

    /** True when the corner toggle for this armor slot is on: nothing renders in that slot (real or cosmetic armor). */
    public boolean ec$isArmorHidden(EquipmentSlot slot);
    public void ec$setArmorHidden(EquipmentSlot slot, boolean hidden);
}
