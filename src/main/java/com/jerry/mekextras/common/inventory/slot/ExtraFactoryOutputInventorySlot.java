package com.jerry.mekextras.common.inventory.slot;

import com.jerry.mekextras.common.tier.ExtraFactoryTier;

import mekanism.api.IContentsListener;
import mekanism.api.functions.ConstantPredicates;
import mekanism.common.inventory.container.slot.ContainerSlotType;
import mekanism.common.inventory.slot.BasicInventorySlot;

import net.neoforged.neoforge.transfer.item.ItemResource;

import org.jspecify.annotations.Nullable;

public class ExtraFactoryOutputInventorySlot extends BasicInventorySlot {

    private final ExtraFactoryTier tier;

    public static ExtraFactoryOutputInventorySlot at(ExtraFactoryTier tier, @Nullable IContentsListener listener, int x, int y) {
        return new ExtraFactoryOutputInventorySlot(tier, listener, x, y);
    }

    private ExtraFactoryOutputInventorySlot(ExtraFactoryTier tier, @Nullable IContentsListener listener, int x, int y) {
        super(ConstantPredicates.alwaysTrueBi(), ConstantPredicates.internalOnly(), ConstantPredicates.alwaysTrue(), null, null, listener, x, y);
        this.tier = tier;
        setSlotType(ContainerSlotType.OUTPUT);
    }

    @Override
    public long capacityAsLong(ItemResource resource) {
        return super.capacityAsLong(resource) * (8L << tier.ordinal());
    }
}
