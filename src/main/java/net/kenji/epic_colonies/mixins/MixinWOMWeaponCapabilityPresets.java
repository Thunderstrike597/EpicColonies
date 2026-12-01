package net.kenji.epic_colonies.mixins;

import net.kenji.epic_colonies.gameasset.EpicColoniesWeaponCategory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import reascer.wom.gameasset.WOMSkills;
import reascer.wom.main.WeaponsOfMinecraft;
import reascer.wom.skill.WOMSkillDataKeys;
import reascer.wom.world.capabilities.item.WOMWeaponCapabilityPresets;
import reascer.wom.world.capabilities.item.WOMWeaponCategories;
import reascer.wom.world.item.WOMItems;
import yesman.epicfight.api.forgeevent.WeaponCapabilityPresetRegistryEvent;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.capabilities.item.CapabilityItem.Styles;
import yesman.epicfight.world.capabilities.item.CapabilityItem.WeaponCategories;
import yesman.epicfight.world.capabilities.item.Style;
import yesman.epicfight.world.capabilities.item.WeaponCapability;
import yesman.epicfight.world.capabilities.item.WeaponCategory;

import java.util.Map;
import java.util.function.Function;
import java.util.function.UnaryOperator;

@Mixin(value = WOMWeaponCapabilityPresets.class, remap = false)
public class MixinWOMWeaponCapabilityPresets {

    @Inject(method = "register", at = @At("TAIL"))
    private static void epicColonies$overrideCategories(WeaponCapabilityPresetRegistryEvent event, CallbackInfo ci) {
        Map<ResourceLocation, Function<Item, CapabilityItem.Builder>> presets = event.getTypeEntry();

        // WOM already has these categories, it just doesn't use them in the presets
        epicColonies$setCategory(presets, "staff", WOMWeaponCategories.STAFF);
        epicColonies$setCategory(presets, "agony", WOMWeaponCategories.AGONY);
        epicColonies$setCategory(presets, "ruine", WOMWeaponCategories.RUINE);

        epicColonies$setCategory(presets, "satsujin", EpicColoniesWeaponCategory.WOM_SATSUJIN);
        epicColonies$setCategory(presets, "solar", EpicColoniesWeaponCategory.WOM_SOLAR);
        epicColonies$setCategory(presets, "evil_tachi", EpicColoniesWeaponCategory.WOM_EVIL_TACHI);
        epicColonies$setCategory(presets, "orbit", EpicColoniesWeaponCategory.WOM_ORBIT);
        epicColonies$setCategory(presets, "blackstar", EpicColoniesWeaponCategory.WOM_BLACKSTAR);

        // These three pick their dual-wield style by checking the OFFHAND weapon's category, so the
        // style check is re-set to accept the new category as well as the original one.
        epicColonies$setCategory(presets, "nova", EpicColoniesWeaponCategory.WOM_NOVA, builder -> builder
                .styleProvider(p -> epicColonies$offhandIs(p, EpicColoniesWeaponCategory.WOM_NOVA, WeaponCategories.TACHI) ? Styles.TWO_HAND : Styles.ONE_HAND)
                .weaponCombinationPredicator(p -> epicColonies$offhandIs(p, EpicColoniesWeaponCategory.WOM_NOVA, WeaponCategories.TACHI)));

        epicColonies$setCategory(presets, "clawed_gauntle", EpicColoniesWeaponCategory.WOM_CLAWED_GAUNTLET, builder -> builder
                .styleProvider(p -> epicColonies$offhandIs(p, EpicColoniesWeaponCategory.WOM_CLAWED_GAUNTLET, WeaponCategories.FIST) ? Styles.TWO_HAND : Styles.ONE_HAND));

        epicColonies$setCategory(presets, "herrscher", EpicColoniesWeaponCategory.WOM_HERRSCHER, builder -> builder
                .styleProvider(MixinWOMWeaponCapabilityPresets::epicColonies$herrscherStyle)
                .weaponCombinationPredicator(p -> epicColonies$offhandIs(p, EpicColoniesWeaponCategory.WOM_HERRSCHER, WeaponCategories.SWORD)));

        // Left alone: torment, ender_blaster, antitheus, moonless, napoleon (already WOM categories)
        // and gesetz (SHIELD — needed for shield guarding).
    }

    /** Wraps WOM's preset: build it exactly as WOM does, then overwrite the category. */
    @Unique
    private static void epicColonies$setCategory(Map<ResourceLocation, Function<Item, CapabilityItem.Builder>> presets,
                                                 String path, WeaponCategory category) {
        presets.computeIfPresent(WeaponsOfMinecraft.identifier(path),
                (id, original) -> item -> original.apply(item).category(category));
    }

    /** Same, plus extra changes on the WeaponCapability builder after WOM's own setup. */
    @Unique
    private static void epicColonies$setCategory(Map<ResourceLocation, Function<Item, CapabilityItem.Builder>> presets,
                                                 String path, WeaponCategory category,
                                                 UnaryOperator<WeaponCapability.Builder> extra) {
        presets.computeIfPresent(WeaponsOfMinecraft.identifier(path), (id, original) -> item -> {
            CapabilityItem.Builder builder = original.apply(item).category(category);
            return builder instanceof WeaponCapability.Builder weaponBuilder ? extra.apply(weaponBuilder) : builder;
        });
    }

    @Unique
    private static boolean epicColonies$offhandIs(LivingEntityPatch<?> patch, WeaponCategory... categories) {
        ItemStack offhand = patch.getOriginal().getOffhandItem();
        WeaponCategory offhandCategory = EpicFightCapabilities.getItemStackCapability(offhand).getWeaponCategory();
        for (WeaponCategory category : categories) {
            if (offhandCategory == category) return true;
        }
        return false;
    }

    /** WOM's Herrscher style provider, unchanged except the offhand check also accepts WOM_HERRSCHER. */
    @Unique
    private static Style epicColonies$herrscherStyle(LivingEntityPatch<?> patch) {
        if (epicColonies$offhandIs(patch, EpicColoniesWeaponCategory.WOM_HERRSCHER, WeaponCategories.SWORD)
                && !patch.getOriginal().getOffhandItem().is(WOMItems.GESETZ.get())) {
            return Styles.TWO_HAND;
        }

        if (patch instanceof PlayerPatch<?> playerPatch) {
            SkillContainer regierung = playerPatch.getSkill(WOMSkills.REGIERUNG);
            if (regierung != null
                    && regierung.getDataManager().getDataValue(WOMSkillDataKeys.CHARGING_TIME.get()) != null
                    && Boolean.TRUE.equals(regierung.getDataManager().getDataValue(WOMSkillDataKeys.HOLDING_STANCE.get()))) {
                return Styles.COMMON;
            }
        }

        return Styles.ONE_HAND;
    }
}