package com.jerry.genextras.common.registries;

import com.jerry.mekextras.MekanismExtras;

import com.jerry.genextras.common.block.naquadah.BlockLeadCoatedLaserFocusMatrix;
import com.jerry.genextras.common.tile.naquadah.TileEntityNaquadahReactorCasing;
import com.jerry.genextras.common.tile.naquadah.TileEntityNaquadahReactorController;
import com.jerry.genextras.common.tile.naquadah.TileEntityNaquadahReactorLogicAdapter;
import com.jerry.genextras.common.tile.naquadah.TileEntityNaquadahReactorLogicAdapter.NaquadahReactorLogic;
import com.jerry.genextras.common.tile.naquadah.TileEntityNaquadahReactorPort;

import mekanism.common.block.prefab.BlockBasicMultiblock;
import mekanism.common.registration.impl.BlockDeferredRegister;
import mekanism.common.registration.impl.BlockRegistryObject;
import mekanism.generators.common.registries.GeneratorsDataComponents;

import mekanism.common.item.block.ItemBlockTooltip;
import net.minecraft.world.level.material.MapColor;

public class GenExtraBlocks {

    private GenExtraBlocks() {}

    public static final BlockDeferredRegister GEN_EXTRA_BLOCKS = new BlockDeferredRegister(MekanismExtras.MOD_ID);

    public static final BlockRegistryObject<BlockBasicMultiblock<TileEntityNaquadahReactorController>, ItemBlockTooltip<BlockBasicMultiblock<TileEntityNaquadahReactorController>>> NAQUADAH_REACTOR_CONTROLLER = GEN_EXTRA_BLOCKS.register("naquadah_reactor_controller", properties -> new BlockBasicMultiblock<>(GenExtraBlockTypes.NAQUADAH_REACTOR_CONTROLLER, BlockBasicMultiblock.defaultProperties(properties).mapColor(MapColor.COLOR_ORANGE)), ItemBlockTooltip::new);
    public static final BlockRegistryObject<BlockBasicMultiblock<TileEntityNaquadahReactorCasing>, ItemBlockTooltip<BlockBasicMultiblock<TileEntityNaquadahReactorCasing>>> NAQUADAH_REACTOR_CASING = GEN_EXTRA_BLOCKS.register("naquadah_reactor_casing", properties -> new BlockBasicMultiblock<>(GenExtraBlockTypes.NAQUADAH_REACTOR_CASING, BlockBasicMultiblock.defaultProperties(properties).mapColor(MapColor.TERRACOTTA_BROWN)), ItemBlockTooltip::new);
    public static final BlockRegistryObject<BlockBasicMultiblock<TileEntityNaquadahReactorPort>, ItemBlockTooltip<BlockBasicMultiblock<TileEntityNaquadahReactorPort>>> NAQUADAH_REACTOR_PORT = GEN_EXTRA_BLOCKS.register("naquadah_reactor_port", properties -> new BlockBasicMultiblock<>(GenExtraBlockTypes.NAQUADAH_REACTOR_PORT, BlockBasicMultiblock.defaultProperties(properties).mapColor(MapColor.TERRACOTTA_BROWN)), ItemBlockTooltip::new);
    public static final BlockRegistryObject<BlockBasicMultiblock<TileEntityNaquadahReactorLogicAdapter>, ItemBlockTooltip<BlockBasicMultiblock<TileEntityNaquadahReactorLogicAdapter>>> NAQUADAH_REACTOR_LOGIC_ADAPTER = GEN_EXTRA_BLOCKS.register("naquadah_reactor_logic_adapter",
            properties -> new BlockBasicMultiblock<>(GenExtraBlockTypes.NAQUADAH_REACTOR_LOGIC_ADAPTER, BlockBasicMultiblock.defaultProperties(properties).mapColor(MapColor.TERRACOTTA_BROWN)),
            (block, properties) -> new ItemBlockTooltip<>(block, properties.component(GenExtraDataComponents.NAQUADAH_LOGIC_TYPE, NaquadahReactorLogic.DISABLED)
                    .component(GeneratorsDataComponents.ACTIVE_COOLED, false)));
    public static final BlockRegistryObject<BlockLeadCoatedLaserFocusMatrix, ItemBlockTooltip<BlockLeadCoatedLaserFocusMatrix>> LEAD_COATED_LASER_FOCUS_MATRIX = GEN_EXTRA_BLOCKS.register("lead_coated_laser_focus_matrix", BlockLeadCoatedLaserFocusMatrix::new, ItemBlockTooltip::new);
}
