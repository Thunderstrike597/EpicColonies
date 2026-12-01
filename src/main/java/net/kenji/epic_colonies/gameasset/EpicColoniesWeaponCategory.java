package net.kenji.epic_colonies.gameasset;

import yesman.epicfight.world.capabilities.item.WeaponCategory;

public enum EpicColoniesWeaponCategory implements WeaponCategory {
    DUAL_SWORDS(null),
    EFN_CRESCENTMOON(null),
    EFN_BEASTCLAWS(null),
    EFN_SCYTH(null),
    EFN_BLOODLUST(null),
    EFN_KUSABIMARU(null),
    EFN_BROADBLADE(null),
    EFN_SHORTSWORD(null),
    EFN_RUINSGREATSWORD(null),
    EFN_THORNWHEEL(null),
    EFN_MEENLANCE(null),
    EFN_AETHERIAL_DUSK(null),
    EFN_EXSILIUMGLADIUS(null),
    EFN_PIONEER(null),
    WOM_SATSUJIN(null),
    WOM_HERRSCHER(null),
    WOM_SOLAR(null),
    WOM_EVIL_TACHI(null),
    WOM_ORBIT(null),
    WOM_NOVA(null),
    WOM_BLACKSTAR(null),
    WOM_CLAWED_GAUNTLET(null);



    int id = 0;
    final WeaponCategory parentCategory ;
    EpicColoniesWeaponCategory(WeaponCategory parent){
        id = ENUM_MANAGER.assign(this);
        parentCategory = parent;
    };
    @Override
    public int universalOrdinal() {
        return id;
    }
}
