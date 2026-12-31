package com.jerry.mekextras.api.upgrade;

import mekanism.api.Upgrade;

/// Upgrades added by Extras. Mekanism 26.1 still models upgrades as an enum, so [com.jerry.mekextras.mixin.MixinUpgrade] appends these constants while the enum initializes.
///
/// Only read these after [Upgrade] has been initialized; [#init()] can be used to force that.
public final class ExtraUpgrade {

    public static Upgrade STACK;
    public static Upgrade IONIC_MEMBRANE;
    public static Upgrade CREATIVE;

    private ExtraUpgrade() {}

    /// Ensures Mekanism's upgrade enum, and therefore the fields of this class, are initialized.
    public static void init() {
        Upgrade.values();
    }
}
