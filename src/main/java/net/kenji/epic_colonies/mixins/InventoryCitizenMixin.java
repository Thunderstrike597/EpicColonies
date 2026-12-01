package net.kenji.epic_colonies.mixins;

import com.minecolonies.api.inventory.InventoryCitizen;
import net.kenji.epic_colonies.cosmetic.ICosmeticArmorHolder;
import net.kenji.epic_colonies.offhand.ICitizenOffhandHolder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = InventoryCitizen.class, remap = false)
public abstract class InventoryCitizenMixin implements ICosmeticArmorHolder, ICitizenOffhandHolder {
    @Unique
    private static final String EC_KEY = "epic_colonies:cosmetic_armor";
    @Unique private final NonNullList<ItemStack> ec$cosmetic = NonNullList.withSize(4, ItemStack.EMPTY); // index = EquipmentSlot.getIndex()

    @Unique
    private static final String EC_OFFHAND_KEY = "epic_colonies:offhand";
    @Unique private final NonNullList<ItemStack> ec$offhand = NonNullList.withSize(1, ItemStack.EMPTY);

    @Unique
    private static final String EC_HIDDEN_KEY = "epic_colonies:hidden_armor";
    /** Bit n set = armor slot with EquipmentSlot.getIndex() == n is hidden (FEET=0 .. HEAD=3). */
    @Unique private byte ec$hiddenMask = 0;


    @Override
    public NonNullList<ItemStack> ec$getCosmeticArmor() { return ec$cosmetic; }
    @Override
    public ItemStack ec$getCosmeticArmorItemFromSlot(EquipmentSlot slot) {
        // Only humanoid armor: hand slots and 1.21's BODY slot share indices 0/1 with FEET/LEGS,
        // so without this MAINHAND/BODY would return the cosmetic boots.
        return slot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR ? ec$cosmetic.get(slot.getIndex()) : ItemStack.EMPTY;
    }

    @Override
    public boolean ec$isArmorHidden(EquipmentSlot slot) {
        return slot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR && (ec$hiddenMask & (1 << slot.getIndex())) != 0;
    }

    @Override
    public void ec$setArmorHidden(EquipmentSlot slot, boolean hidden) {
        if (slot.getType() != EquipmentSlot.Type.HUMANOID_ARMOR) return;
        int bit = 1 << slot.getIndex();
        ec$hiddenMask = (byte) (hidden ? (ec$hiddenMask | bit) : (ec$hiddenMask & ~bit));
    }
    @Override
    public NonNullList<ItemStack> ec$getOffhand() { return ec$offhand; }

    @Inject(method = "write", at = @At("TAIL"))
    private void ec$write(HolderLookup.Provider provider, CompoundTag tag, CallbackInfo ci) {
        ListTag list = new ListTag();
        for (int i = 0; i < 4; i++) if (!ec$cosmetic.get(i).isEmpty()) {
            CompoundTag t = new CompoundTag(); t.putByte("Slot", (byte) i);
            list.add(ec$cosmetic.get(i).save(provider, t));
        }
        tag.put(EC_KEY, list);

        if (!ec$offhand.get(0).isEmpty()) {
            tag.put(EC_OFFHAND_KEY, ec$offhand.get(0).save(provider, new CompoundTag()));
        }

        // Saved with the colony AND sent in the citizen view sync, so every client sees the same hidden slots.
        tag.putByte(EC_HIDDEN_KEY, ec$hiddenMask);
    }

    @Inject(method = "read", at = @At("TAIL"))
    private void ec$read(HolderLookup.Provider provider, CompoundTag tag, CallbackInfo ci) {
        for (int i = 0; i < 4; i++) ec$cosmetic.set(i, ItemStack.EMPTY);
        for (Tag t : tag.getList(EC_KEY, Tag.TAG_COMPOUND)) {
            CompoundTag c = (CompoundTag) t; int s = c.getByte("Slot");
            if (s >= 0 && s < 4) ec$cosmetic.set(s, ItemStack.parseOptional(provider, c));
        }

        // Always reset first: the client-side view re-reads this tag on every sync, so a removed offhand must clear.
        ec$offhand.set(0, tag.contains(EC_OFFHAND_KEY, Tag.TAG_COMPOUND) ? ItemStack.parseOptional(provider, tag.getCompound(EC_OFFHAND_KEY)) : ItemStack.EMPTY);

        // getByte returns 0 when missing, so old saves / a cleared mask both read as "nothing hidden".
        ec$hiddenMask = tag.getByte(EC_HIDDEN_KEY);
    }
}
