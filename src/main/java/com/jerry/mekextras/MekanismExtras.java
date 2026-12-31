package com.jerry.mekextras;

import com.jerry.mekextras.common.ExtrasLang;
import com.jerry.mekextras.common.command.builders.ExtraBuilders.NaquadahReactorBuilder;
import com.jerry.mekextras.common.command.builders.ExtraBuilders.ReinforcedMatrixBuilder;
import com.jerry.mekextras.common.config.ExtraConfig;
import com.jerry.mekextras.common.integration.ExtrasHooks;
import com.jerry.mekextras.common.item.block.machine.ItemBlockExtraFluidTank.FluidTankCauldronInteraction;
import com.jerry.mekextras.common.item.block.machine.ItemBlockExtraFluidTank.FluidTankItemDispenseBehavior;
import com.jerry.mekextras.common.lib.multiblock.ExtraMultiblocks;
import com.jerry.mekextras.common.network.ExtraPacketHandler;
import com.jerry.mekextras.common.registries.*;

import com.jerry.genextras.common.registries.GenExtraFluids;

import mekanism.common.Mekanism;
import mekanism.common.base.IModModule;
import mekanism.common.command.CommandMek;
import mekanism.common.command.builders.BuildCommand;
import mekanism.common.lib.Version;
import mekanism.common.registration.impl.BlockRegistryObject;

import net.minecraft.core.cauldron.CauldronInteractions;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.DispenserBlock;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import com.mojang.logging.LogUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

import java.util.Objects;

@Mod(MekanismExtras.MOD_ID)
public class MekanismExtras implements IModModule {

    public static final String MOD_ID = "mekanism_extras";
    public static final String MOD_NAME = "MekanismExtras";
    public static final String FOLD_NAME = "Mekanism-Extras";

    private final ExtraPacketHandler extraPacketHandler;

    @Nullable
    public static MekanismExtras instance;

    public static final ExtrasHooks hooks = new ExtrasHooks();

    public final Version versionNumber;

    public static final Logger LOGGER = LogUtils.getLogger();

    public MekanismExtras(ModContainer modContainer, IEventBus modEventBus) {
        Mekanism.addModule(instance = this);
        versionNumber = new Version(modContainer);
        ExtraConfig.registerConfigs(modContainer);
        NeoForge.EVENT_BUS.addListener(this::registerCommands);
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(ExtraConfig::onConfigLoad);
        ExtraItems.register(modEventBus);
        ExtraBlocks.register(modEventBus);
        ExtraFluids.register(modEventBus);
        ExtraChemicals.register(modEventBus);
        ExtraContainerTypes.register(modEventBus);
        ExtraTileEntityTypes.register(modEventBus);
        ExtraCreativeTabs.register(modEventBus);
        ExtraRecipeSerializersInternal.register(modEventBus);
        ExtraDataComponents.register(modEventBus);
        ExtraMultiblocks.register(modEventBus);

        // MoreMachine
        // registerMoreMachineFactory(modEventBus);
        // registerAdvancedFactory(modEventBus);

        extraPacketHandler = new ExtraPacketHandler(modEventBus, versionNumber);
        hooks.hookConstructor(modContainer, modEventBus);
    }

    public static ExtraPacketHandler extraPacketHandler() {
        return Objects.requireNonNull(instance).extraPacketHandler;
    }

    public static Identifier rl(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // Mekanism 26.1 registers dispenser behaviors from code rather than from the datapack.
        event.enqueueWork(() -> {
            ExtraFluids.EXTRA_FLUIDS.registerBucketDispenserBehavior();
            if (hooks.mekanismGenerators.isLoaded()) {
                GenExtraFluids.GEN_EXTRA_FLUIDS.registerBucketDispenserBehavior();
            }
            registerFluidTankBehaviors(ExtraBlocks.ABSOLUTE_FLUID_TANK, ExtraBlocks.SUPREME_FLUID_TANK, ExtraBlocks.COSMIC_FLUID_TANK, ExtraBlocks.INFINITE_FLUID_TANK);
        });
    }

    private static void registerFluidTankBehaviors(BlockRegistryObject<?, ?>... tanks) {
        for (BlockRegistryObject<?, ?> tank : tanks) {
            Item item = tank.getItemHolder().value();
            DispenserBlock.registerBehavior(item, FluidTankItemDispenseBehavior.INSTANCE);
            CauldronInteractions.EMPTY.put(item, FluidTankCauldronInteraction.INSTANCE);
            CauldronInteractions.WATER.put(item, FluidTankCauldronInteraction.INSTANCE);
            CauldronInteractions.LAVA.put(item, FluidTankCauldronInteraction.INSTANCE);
        }
    }

    private void registerCommands(RegisterCommandsEvent event) {
        BuildCommand.register("reinforced_matrix", ExtrasLang.REINFORCED_MATRIX, new ReinforcedMatrixBuilder());
        if (hooks.mekanismGenerators.isLoaded()) {
            BuildCommand.register("naquadah", ExtrasLang.NAQUADAH_REACTOR, new NaquadahReactorBuilder());
        }
        event.getDispatcher().register(CommandMek.register());

        Mekanism.logger.info("Loaded 'Mekanism: Extras' module.");
    }

    // private void registerAdvancedFactory(IEventBus modEventBus) {
    // if (hooks.mekmm.isLoaded()) {
    // ExtraAdvancedFactoryBlocks.AF_BLOCKS.register(modEventBus);
    // ExtraAdvancedFactoryContainerTypes.AF_CONTAINER_TYPES.register(modEventBus);
    // ExtraAdvancedFactoryTileEntityTypes.AF_TILE_ENTITY_TYPES.register(modEventBus);
    // }
    // }

    // private void registerMoreMachineFactory(IEventBus modEventBus) {
    // if (hooks.mekmm.isLoaded()) {
    // ExtraMoreMachineBlocks.MM_BLOCKS.register(modEventBus);
    // ExtraMoreMachineContainerTypes.MM_CONTAINER_TYPES.register(modEventBus);
    // ExtraMoreMachineTileEntityTypes.MM_TILE_ENTITY_TYPES.register(modEventBus);
    // }
    // }

    @Override
    public Version getVersion() {
        return versionNumber;
    }

    @Override
    public String getName() {
        return "Extras";
    }
}
