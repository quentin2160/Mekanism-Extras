package com.jerry.mekextras.common.item.block;

import com.jerry.mekextras.api.tier.AdvancedTier;

import mekanism.common.block.interfaces.IHasDescription;
import mekanism.common.item.block.ItemBlockTooltip;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

/// Mekanism's description and details tooltips combined with the name color of an Extras tier.
public class ItemBlockExtraTooltip<BLOCK extends Block & IHasDescription> extends ItemBlockTooltip<BLOCK> {

    private final AdvancedTier advancedTier;

    public ItemBlockExtraTooltip(BLOCK block, boolean hasDetails, AdvancedTier advancedTier, Properties properties) {
        super(block, hasDetails, properties);
        this.advancedTier = advancedTier;
    }

    public AdvancedTier getAdvancedTier() {
        return advancedTier;
    }

    @Override
    public Component getName(ItemStack stack) {
        return super.getName(stack).copy().withStyle(style -> style.withColor(advancedTier.getTextColor()));
    }
}
