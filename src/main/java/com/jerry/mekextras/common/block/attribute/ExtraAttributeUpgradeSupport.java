package com.jerry.mekextras.common.block.attribute;

import com.jerry.mekextras.api.upgrade.ExtraUpgrade;

import mekanism.api.Upgrade;
import mekanism.common.block.attribute.AttributeUpgradeSupport;

public final class ExtraAttributeUpgradeSupport {

    static {
        ExtraUpgrade.init();
    }

    public static final AttributeUpgradeSupport EXTRA_MACHINE_UPGRADES = AttributeUpgradeSupport.create(Upgrade.SPEED, Upgrade.ENERGY, Upgrade.MUFFLING, ExtraUpgrade.STACK, ExtraUpgrade.CREATIVE);
    public static final AttributeUpgradeSupport EXTRA_ADVANCED_MACHINE_UPGRADES = AttributeUpgradeSupport.create(Upgrade.SPEED, Upgrade.ENERGY, Upgrade.CHEMICAL, Upgrade.MUFFLING, ExtraUpgrade.STACK, ExtraUpgrade.CREATIVE);
    public static final AttributeUpgradeSupport ELECTRIC_PUMP = AttributeUpgradeSupport.create(Upgrade.SPEED, Upgrade.ENERGY, Upgrade.FILTER, ExtraUpgrade.IONIC_MEMBRANE);

    private ExtraAttributeUpgradeSupport() {}
}
