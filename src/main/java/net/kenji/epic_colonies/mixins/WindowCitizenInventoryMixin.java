package net.kenji.epic_colonies.mixins;

import com.minecolonies.api.colony.ICitizen;
import com.minecolonies.api.inventory.container.ContainerCitizenInventory;
import com.minecolonies.core.client.gui.containers.WindowCitizenInventory;
import net.kenji.epic_colonies.cosmetic.CosmeticArmorSlot;
import net.kenji.epic_colonies.cosmetic.ICosmeticArmorHolder;
import net.kenji.epic_colonies.offhand.CitizenOffhandSlot;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * CLIENT-only mixin: draws slot backgrounds for the cosmetic row and the offhand slot, plus the "hide armor" corner
 * toggles on each cosmetic slot (the menu mixin adds the actual slots;
 * the texture has no frames there, so without this the items would float on the grey panel).
 */
@Mixin(value = WindowCitizenInventory.class, remap = false)
public abstract class WindowCitizenInventoryMixin extends AbstractContainerScreen<ContainerCitizenInventory> {

    /** Same texture MineColonies blits its armor slot frames from: u=0, v=300, 18x18 on a 350x350 sheet. */
    @Unique
    private static final ResourceLocation EC$CITIZEN_TEXTURE = ResourceLocation.fromNamespaceAndPath("minecolonies", "textures/gui/citizen_container.png");

    protected WindowCitizenInventoryMixin(ContainerCitizenInventory menu, Inventory inv, Component title) {
        super(menu, inv, title);
    }

    /**
     * Row-count fix.
     *
     * MineColonies' constructor derives the citizen inventory height from the TOTAL slot count of the menu:
     *     inventoryRows = (menu.getItems().size() - 36) / 9;
     * That count includes MineColonies' 4 armor slots and every slot we append. 4 armor + 4 cosmetic = 8 still
     * rounded down to the right answer; the offhand slot made it 9 and the screen drew a phantom extra row,
     * pushing the player-inventory background/label out of line with the real (hard-coded) slot positions.
     *
     * We hide our own slots from that one size() call (the only NonNullList.size() in the constructor),
     * so it stays correct however many slots we add in future.
     */
    @Redirect(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/NonNullList;size()I"), remap = false)
    private int ec$excludeOurSlotsFromRowCount(NonNullList<?> items, ContainerCitizenInventory menu, Inventory inv, Component title) {
        int ours = 0;
        for (Slot slot : menu.slots) {
            if (slot instanceof CosmeticArmorSlot || slot instanceof CitizenOffhandSlot) {
                ours++;
            }
        }
        return items.size() - ours;
    }

    // renderBg overrides a vanilla method, so its runtime name is SRG -> this injector must be remapped (default remap = true).
    @Inject(method = "renderBg", at = @At("TAIL"), remap = true)
    private void ec$drawCosmeticSlotFrames(GuiGraphics graphics, float partialTick, int mouseX, int mouseY, CallbackInfo ci) {
        for (int i = 0; i < CosmeticArmorSlot.ORDER.length; i++) {
            int x = this.leftPos + CosmeticArmorSlot.START_X + i * CosmeticArmorSlot.SPACING - 1; // frame is 1px up/left of the item area
            int y = this.topPos + CosmeticArmorSlot.START_Y - 1;
            graphics.blit(EC$CITIZEN_TEXTURE, x, y, 0.0F, 300.0F, 18, 18, 350, 350);
        }

        // Offhand slot frame, below the cosmetic feet slot.
        graphics.blit(EC$CITIZEN_TEXTURE,
                this.leftPos + CitizenOffhandSlot.X - 1,
                this.topPos + CitizenOffhandSlot.Y - 1,
                0.0F, 300.0F, 18, 18, 350, 350);
    }

    /* ---------------- "hide armor" corner toggles ---------------- */

    /** Same look as Cosmetic Armor Reworked's toggle: dark 1px border, dark fill when off, light fill when on. */
    @Unique private static final int EC$TOGGLE_BORDER = 0xFF0F0F0F;
    @Unique private static final int EC$TOGGLE_OFF = 0xFF2C2C2C;
    @Unique private static final int EC$TOGGLE_ON = 0xFFF0F0F0;

    /**
     * Drawn in renderLabels rather than renderBg: AbstractContainerScreen calls renderLabels AFTER the slot items
     * (but before the carried item and tooltips), so the toggle sits on top of whatever is in the slot instead of
     * being covered by it. The pose is already translated to leftPos/topPos here, so coordinates are screen-local.
     */
    @Inject(method = "renderLabels", at = @At("TAIL"), remap = true)
    private void ec$drawHideToggles(GuiGraphics graphics, int mouseX, int mouseY, CallbackInfo ci) {
        ICosmeticArmorHolder holder = ec$getCosmeticHolder();
        if (holder == null) return;

        graphics.pose().pushPose();
        graphics.pose().translate(0.0F, 0.0F, 250.0F); // above slot items (~150-232), below the carried item and tooltips
        int size = CosmeticArmorSlot.HIDE_BUTTON_SIZE;
        for (int i = 0; i < CosmeticArmorSlot.ORDER.length; i++) {
            int x = CosmeticArmorSlot.hideButtonX(i);
            int y = CosmeticArmorSlot.hideButtonY();
            boolean hidden = holder.ec$isArmorHidden(CosmeticArmorSlot.ORDER[i]);
            graphics.fill(x, y, x + size, y + size, EC$TOGGLE_BORDER);
            graphics.fill(x + 1, y + 1, x + size - 1, y + size - 1, hidden ? EC$TOGGLE_ON : EC$TOGGLE_OFF);
        }
        graphics.pose().popPose();
    }

    /**
     * WindowCitizenInventory doesn't declare mouseClicked, so this adds an override (renamed by reobf like any override).
     * A click on a toggle is consumed here so it never reaches the slot underneath it.
     */
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && this.menu.getCarried().isEmpty()) {
            EquipmentSlot slot = ec$getHoveredToggle(mouseX, mouseY);
            if (slot != null && this.minecraft != null && this.minecraft.player != null && this.minecraft.gameMode != null) {
                int id = CosmeticArmorSlot.hideButtonId(slot);
                this.menu.clickMenuButton(this.minecraft.player, id);                      // instant local flip (prediction)
                this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, id); // the real change, on the server
                this.minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    /**
     * Also an added override. The toggle overlaps the slot's corner, so without this the item tooltip and ours would
     * both show; while hovering a toggle we show only ours.
     */
    @Override
    protected void renderTooltip(GuiGraphics graphics, int mouseX, int mouseY) {
        if (this.menu.getCarried().isEmpty()) {
            EquipmentSlot slot = ec$getHoveredToggle(mouseX, mouseY);
            ICosmeticArmorHolder holder = ec$getCosmeticHolder();
            if (slot != null && holder != null) {
                graphics.renderTooltip(this.font, ec$toggleTooltip(slot, holder.ec$isArmorHidden(slot)), mouseX, mouseY);
                return;
            }
        }
        super.renderTooltip(graphics, mouseX, mouseY);
    }

    @Unique
    @Nullable
    private EquipmentSlot ec$getHoveredToggle(double mouseX, double mouseY) {
        if (ec$getCosmeticHolder() == null) return null; // no cosmetic slots were added to this menu
        int size = CosmeticArmorSlot.HIDE_BUTTON_SIZE;
        double localX = mouseX - this.leftPos;
        double localY = mouseY - this.topPos;
        int y = CosmeticArmorSlot.hideButtonY();
        if (localY < y || localY >= y + size) return null;
        for (int i = 0; i < CosmeticArmorSlot.ORDER.length; i++) {
            int x = CosmeticArmorSlot.hideButtonX(i);
            if (localX >= x && localX < x + size) return CosmeticArmorSlot.ORDER[i];
        }
        return null;
    }

    @Unique
    @Nullable
    private ICosmeticArmorHolder ec$getCosmeticHolder() {
        ICitizen citizen = this.menu.getCitizenData();
        if (citizen != null && citizen.getInventory() instanceof ICosmeticArmorHolder holder) {
            return holder;
        }
        return null;
    }

    /** Indexed by EquipmentSlot.getIndex() (FEET=0 .. HEAD=3); only used for the fallback text. */
    @Unique private static final String[] EC$PART_NAMES = { "Boots", "Leggings", "Chestplate", "Helmet" };

    /**
     * translatableWithFallback, so it reads fine without a lang file; add the keys to en_us.json to change the text.
     * Keys: gui.epic_colonies.hide_armor.<head|chest|legs|feet> and gui.epic_colonies.show_armor.<...>
     * (No enum switch on purpose - those compile to a synthetic $1 class, which is best kept out of mixins.)
     */
    @Unique
    private static Component ec$toggleTooltip(EquipmentSlot slot, boolean hidden) {
        String part = slot.getName(); // "head" / "chest" / "legs" / "feet"
        String partName = EC$PART_NAMES[slot.getIndex()];
        return hidden
                ? Component.translatableWithFallback("gui.epic_colonies.show_armor." + part, "Show " + partName)
                : Component.translatableWithFallback("gui.epic_colonies.hide_armor." + part, "Hide " + partName);
    }
}
