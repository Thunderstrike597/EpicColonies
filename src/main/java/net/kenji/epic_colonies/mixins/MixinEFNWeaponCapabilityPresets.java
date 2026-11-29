package net.kenji.epic_colonies.mixins;

import com.hm.efn.gameasset.EFNWeaponCapabilityPresets;
import com.hm.efn.gameasset.EFNWeaponCategories;
import net.kenji.epic_colonies.gameasset.EpicColoniesWeaponCategory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.api.event.EpicFightEventHooks;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.capabilities.item.WeaponCategory;

import java.util.Map;
import java.util.function.Function;

@Mixin(value = EFNWeaponCapabilityPresets.class, remap = false)
public class MixinEFNWeaponCapabilityPresets {

    @Inject(method = "registerPresets", at = @At("TAIL"))
    private static void epicColonies$overrideCategories(CallbackInfo ci) {
        EpicFightEventHooks.Registry.WEAPON_CAPABILITY_PRESET.registerEvent((event) -> {

            Map<ResourceLocation, Function<Item, ? extends CapabilityItem.Builder<?>>> presets = event.getTypeEntry();

            epicColonies$setCategory(presets, "murasama", EFNWeaponCategories.EFN_HF_MURASAMA);
            epicColonies$setCategory(presets, "hf_blade", EFNWeaponCategories.EFN_HF_MURASAMA);
            epicColonies$setCategory(presets, "crescentmoon", EpicColoniesWeaponCategory.EFN_CRESCENTMOON);
            epicColonies$setCategory(presets, "beastclaw", EpicColoniesWeaponCategory.EFN_BEASTCLAWS);
            epicColonies$setCategory(presets, "scythe", EpicColoniesWeaponCategory.EFN_SCYTH);
            epicColonies$setCategory(presets, "bloodlust", EpicColoniesWeaponCategory.EFN_BLOODLUST);
            epicColonies$setCategory(presets, "kusabimaru", EpicColoniesWeaponCategory.EFN_KUSABIMARU);
            epicColonies$setCategory(presets, "broadblade", EpicColoniesWeaponCategory.EFN_BROADBLADE);
            epicColonies$setCategory(presets, "shortsword", EpicColoniesWeaponCategory.EFN_SHORTSWORD);
            epicColonies$setCategory(presets, "ruinsgreatsword", EpicColoniesWeaponCategory.EFN_RUINSGREATSWORD);
            epicColonies$setCategory(presets, "thornwheel", EpicColoniesWeaponCategory.EFN_THORNWHEEL);
            epicColonies$setCategory(presets, "meenlance", EpicColoniesWeaponCategory.EFN_MEENLANCE);
            epicColonies$setCategory(presets, "aetherialdusk", EpicColoniesWeaponCategory.EFN_AETHERIAL_DUSK);
            epicColonies$setCategory(presets, "exsiliumgladius", EpicColoniesWeaponCategory.EFN_EXSILIUMGLADIUS);
            epicColonies$setCategory(presets, "pioneer", EpicColoniesWeaponCategory.EFN_PIONEER);

        });
    }

    /** Wraps EFN's preset: build it exactly as EFN does, then overwrite the category. */
    @Unique
    private static void epicColonies$setCategory(Map<ResourceLocation, Function<Item, ? extends CapabilityItem.Builder<?>>> presets,
                                                 String path, WeaponCategory category) {
        presets.computeIfPresent(ResourceLocation.fromNamespaceAndPath("efn", path),
                (id, original) -> item -> original.apply(item).category(category));
    }
}