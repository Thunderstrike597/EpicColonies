package net.kenji.epic_colonies.cosmetic;

import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class CosmeticArmorSlot extends Slot {

    /** Top-left of the first (head) slot's item area, relative to the screen's leftPos/topPos. Shared with the screen mixin. */
    public static final int START_X = 170;
    public static final int START_Y = 98;
    public static final int SPACING = 18;

    /** Left to right on screen: head, chest, legs, feet. */
    public static final EquipmentSlot[] ORDER = { EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET };

    /* ---------------- "hide armor" corner toggle ---------------- */

    /** The toggle is a 5x5 square sitting on the top-left corner of each cosmetic slot frame. */
    public static final int HIDE_BUTTON_SIZE = 5;

    /**
     * Menu button ids sent through vanilla's ServerboundContainerButtonClickPacket (AbstractContainerMenu#clickMenuButton).
     * Offset so they can't collide with anything else that might use button ids on this menu.
     * id = HIDE_BUTTON_ID_BASE + EquipmentSlot.getIndex()  (FEET=0 .. HEAD=3)
     */
    public static final int HIDE_BUTTON_ID_BASE = 7300;

    public static int hideButtonId(EquipmentSlot slot) {
        return HIDE_BUTTON_ID_BASE + slot.getIndex();
    }

    /** Inverse of {@link #hideButtonId}; null if the id isn't one of ours. */
    @Nullable
    public static EquipmentSlot slotFromHideButtonId(int id) {
        int index = id - HIDE_BUTTON_ID_BASE;
        return index >= 0 && index < 4 ? EquipmentSlot.byTypeAndIndex(EquipmentSlot.Type.ARMOR, index) : null;
    }

    /** Toggle position relative to leftPos/topPos for the i-th cosmetic slot in {@link #ORDER}: the frame's top-left pixel. */
    public static int hideButtonX(int orderIndex) {
        return START_X + orderIndex * SPACING - 1;
    }

    public static int hideButtonY() {
        return START_Y - 1;
    }

    private final EquipmentSlot equipmentSlot;

    public CosmeticArmorSlot(CosmeticArmorContainer container, EquipmentSlot equipmentSlot, int x, int y) {
        // container index == EquipmentSlot.getIndex(), matching MineColonies' armorInventory convention
        super(container, equipmentSlot.getIndex(), x, y);
        this.equipmentSlot = equipmentSlot;
    }

    public EquipmentSlot getEquipmentSlot() { return equipmentSlot; }

    /**
     * Anything that equips into this slot: armor, plus Equipable items like carved pumpkins / skulls on the head,
     * and modded armor via Forge's IForgeItem#getEquipmentSlot.
     * Deliberately NOT applying MineColonies' guard-gear building-level restriction - showing gear above the
     * building level is the point of cosmetics.
     */
    @Override
    public boolean mayPlace(ItemStack stack) {
        return !stack.isEmpty() && LivingEntity.getEquipmentSlotForItem(stack) == equipmentSlot;
    }

    @Override public int getMaxStackSize() { return 1; }

    @Override public int getMaxStackSize(ItemStack stack) { return 1; }

    /** Vanilla's faded armor outlines when the slot is empty. */
    @Nullable
    @Override
    public Pair<ResourceLocation, ResourceLocation> getNoItemIcon() {
        ResourceLocation icon = switch (equipmentSlot) {
            case HEAD -> InventoryMenu.EMPTY_ARMOR_SLOT_HELMET;
            case CHEST -> InventoryMenu.EMPTY_ARMOR_SLOT_CHESTPLATE;
            case LEGS -> InventoryMenu.EMPTY_ARMOR_SLOT_LEGGINGS;
            default -> InventoryMenu.EMPTY_ARMOR_SLOT_BOOTS;
        };
        return Pair.of(InventoryMenu.BLOCK_ATLAS, icon);
    }
}