package net.kenji.epic_colonies.gameasset;

import yesman.epicfight.world.capabilities.item.WeaponCategory;

public enum EpicColoniesWeaponCategory implements WeaponCategory {
    DUAL_SWORDS(),
    EFN_CRESCENTMOON(),
    EFN_BEASTCLAWS(),
    EFN_SCYTH(),
    EFN_BLOODLUST(),
    EFN_KUSABIMARU(),
    EFN_BROADBLADE(),
    EFN_SHORTSWORD(),
    EFN_RUINSGREATSWORD(),
    EFN_THORNWHEEL(),
    EFN_MEENLANCE(),
    EFN_AETHERIAL_DUSK(),
    EFN_EXSILIUMGLADIUS(),
    EFN_PIONEER();

    int id = 0;
    EpicColoniesWeaponCategory(){
        id = ENUM_MANAGER.assign(this);
    };
    @Override
    public int universalOrdinal() {
        return id;
    }
}
