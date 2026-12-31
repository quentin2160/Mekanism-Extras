package com.jerry.mekextras.common.content.network.transmitter;

import com.jerry.mekextras.common.util.IExtraUpgradeableTransmitter;

import mekanism.common.content.network.transmitter.ThermodynamicConductor;
import mekanism.common.tile.transmitter.TileEntityTransmitter;
import mekanism.common.upgrade.transmitter.ThermodynamicConductorUpgradeData;

import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;

public class ExtraThermodynamicConductor extends ThermodynamicConductor implements IExtraUpgradeableTransmitter<ThermodynamicConductorUpgradeData> {

    public ExtraThermodynamicConductor(Holder<Block> blockProvider, TileEntityTransmitter tile) {
        super(blockProvider, tile);
    }

    @Override
    public void onContentsChanged() {
        // Loading the stored heat fires this before the tile has a level, which would make vanilla discard the block entity.
        if (getTransmitterTile().hasLevel()) {
            super.onContentsChanged();
        }
    }
}
