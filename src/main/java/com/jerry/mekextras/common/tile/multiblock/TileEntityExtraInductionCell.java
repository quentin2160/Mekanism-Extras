package com.jerry.mekextras.common.tile.multiblock;

import com.jerry.mekextras.common.block.attribute.ExtraAttribute;
import com.jerry.mekextras.common.tier.ExtraInductionCellTier;
import mekanism.api.IContentsListener;
import mekanism.api.energy.IEnergyContainer;
import mekanism.common.capabilities.holder.single.ISingleContainerHolder;
import mekanism.common.tile.prefab.TileEntityInternalMultiblock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.UnknownNullability;
import mekanism.common.capabilities.energy.MachineEnergyContainer;

public class TileEntityExtraInductionCell extends TileEntityInternalMultiblock {

    @UnknownNullability// Initialized via getInitialEnergyContainer
    private MachineEnergyContainer<TileEntityExtraInductionCell> energyContainer;
    public final ExtraInductionCellTier tier;

    public TileEntityExtraInductionCell(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        tier = ExtraAttribute.getAdvancedTierNN(blockProvider, ExtraInductionCellTier.class);
        super(blockProvider, pos, state);
    }

    @Override
    protected ISingleContainerHolder<IEnergyContainer> getInitialEnergyContainer(IContentsListener listener) {
        energyContainer = MachineEnergyContainer.internal(this, listener);
        return _ -> energyContainer;
    }

    public MachineEnergyContainer<TileEntityExtraInductionCell> energyContainer() {
        return energyContainer;
    }
}
