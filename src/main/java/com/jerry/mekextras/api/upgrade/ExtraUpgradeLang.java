package com.jerry.mekextras.api.upgrade;

import mekanism.api.text.ILangEntry;

/// Translation keys for the upgrades of [ExtraUpgrade].
public enum ExtraUpgradeLang implements ILangEntry {

    STACK("stack"),
    STACK_DESCRIPTION("stack.description"),
    IONIC_MEMBRANE("ionic_membrane"),
    IONIC_MEMBRANE_DESCRIPTION("ionic_membrane.description"),
    CREATIVE("creative"),
    CREATIVE_DESCRIPTION("creative.description");

    private final String key;

    ExtraUpgradeLang(String path) {
        this.key = "upgrade.mekanism_extras." + path;
    }

    @Override
    public String getTranslationKey() {
        return key;
    }
}
