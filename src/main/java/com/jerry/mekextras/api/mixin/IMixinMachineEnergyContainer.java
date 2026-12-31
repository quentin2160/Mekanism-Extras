package com.jerry.mekextras.api.mixin;

import mekanism.api.Upgrade;

/// Updates Mekanism machine energy containers when an Extras upgrade changes their limits.
public interface IMixinMachineEnergyContainer {

    /// Refreshes usage and capacity after changes to the machine's upgrades.
    void mekextras$extraUpdateMaxEnergy();

    /// Applies the changed upgrade if Mekanism does not already handle it.
    void mekextras$extraRecalculateUpgrades(Upgrade upgrade);
}
