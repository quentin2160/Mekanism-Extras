package com.jerry.mekextras.common.tier;

import com.jerry.mekextras.api.tier.IAdvancedTier;

import mekanism.api.text.EnumColor;
import mekanism.api.text.ILangEntry;
import mekanism.common.util.text.TextUtils;

import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

/// Exposes the capacities and transfer limits of Extras storage blocks.
public interface IAdvancedStorageTier extends IAdvancedTier {

    long getCapacity();

    int getTransferRate();

    /// Capacity tooltips use the Extras level's color.
    default void addCapacityTooltip(Consumer<Component> builder, ILangEntry capacityLang) {
        builder.accept(capacityLang.translateColored(getAdvanceTier().getTextColor(), EnumColor.GRAY, TextUtils.format(getCapacity())));
    }
}
