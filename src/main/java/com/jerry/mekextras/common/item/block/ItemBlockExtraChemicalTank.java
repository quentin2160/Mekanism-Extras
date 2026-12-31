package com.jerry.mekextras.common.item.block;

import com.jerry.mekextras.common.registries.ExtraDataComponents;
import com.jerry.mekextras.common.tier.ExtraChemicalTankTier;
import com.jerry.mekextras.common.tile.TileEntityExtraChemicalTank;

import mekanism.common.block.prefab.BlockTile.BlockTileModel;
import mekanism.common.component.component.AttachedEjector;
import mekanism.common.component.component.AttachedSideConfig;
import mekanism.common.component.component.AttachedSideConfig.LightConfigInfo;
import mekanism.common.component.containers.type.ContainerType;
import mekanism.common.content.blocktype.Machine;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.registries.MekanismDataComponents;
import mekanism.common.tile.TileEntityChemicalTank.GasMode;
import mekanism.common.util.ItemAccessUtils;
import mekanism.common.util.StorageUtils;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Consumer;

public class ItemBlockExtraChemicalTank extends ItemBlockExtraTooltip<BlockTileModel<TileEntityExtraChemicalTank, Machine<TileEntityExtraChemicalTank>>> {

    private static final AttachedSideConfig SIDE_CONFIG = createSideConfig();

    private static AttachedSideConfig createSideConfig() {
        Map<TransmissionType, LightConfigInfo> configInfo = new EnumMap<>(TransmissionType.class);
        configInfo.put(TransmissionType.ITEM, LightConfigInfo.FRONT_OUT_NO_EJECT);
        configInfo.put(TransmissionType.CHEMICAL, LightConfigInfo.FRONT_OUT_EJECT);
        return new AttachedSideConfig(configInfo);
    }

    public ItemBlockExtraChemicalTank(BlockTileModel<TileEntityExtraChemicalTank, Machine<TileEntityExtraChemicalTank>> block, ExtraChemicalTankTier tier, Properties properties) {
        super(block, true, tier.getAdvanceTier(), properties
                .component(ExtraDataComponents.CHEMICAL_TANK_TIER, tier)
                .component(MekanismDataComponents.DUMP_MODE, GasMode.IDLE)
                .component(MekanismDataComponents.EJECTOR, AttachedEjector.DEFAULT)
                .component(MekanismDataComponents.SIDE_CONFIG, SIDE_CONFIG));
    }

    @Override
    @Deprecated
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltipAdder, TooltipFlag flag) {
        StorageUtils.addStoredSubstance(ItemAccessUtils.sideEffectFreeAccess(stack), tooltipAdder, false);
        super.appendHoverText(stack, context, tooltipDisplay, tooltipAdder, flag);
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return StorageUtils.isBarVisible(stack);
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return StorageUtils.getBarWidth(stack);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return ContainerType.CHEMICAL.getRGBDurabilityForDisplay(stack);
    }
}
