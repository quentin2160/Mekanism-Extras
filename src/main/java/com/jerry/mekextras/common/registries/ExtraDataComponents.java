package com.jerry.mekextras.common.registries;

import com.jerry.mekextras.MekanismExtras;
import com.jerry.mekextras.common.tier.ExtraBinTier;
import com.jerry.mekextras.common.tier.ExtraChemicalTankTier;
import com.jerry.mekextras.common.tier.ExtraEnergyCubeTier;
import com.jerry.mekextras.common.tier.ExtraFactoryTier;
import com.jerry.mekextras.common.tier.ExtraFluidTankTier;
import com.jerry.mekextras.common.tier.ExtraInductionCellTier;
import com.jerry.mekextras.common.tier.ExtraInductionProviderTier;
import com.jerry.mekextras.common.tier.RadioactiveWasteBarrelTier;
import com.jerry.mekextras.common.tier.transmitter.ExtraCableTier;
import com.jerry.mekextras.common.tier.transmitter.ExtraConductorTier;
import com.jerry.mekextras.common.tier.transmitter.ExtraPipeTier;
import com.jerry.mekextras.common.tier.transmitter.ExtraTransporterTier;
import com.jerry.mekextras.common.tier.transmitter.ExtraTubeTier;

import mekanism.common.registration.MekanismDeferredHolder;
import mekanism.common.registration.impl.DataComponentDeferredRegister;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.item.component.TooltipProvider;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.tooltip.TooltipAppender;
import net.neoforged.neoforge.event.RegisterTooltipAppendersEvent;

import java.util.function.Supplier;

public final class ExtraDataComponents {

    private static final DataComponentDeferredRegister DATA_COMPONENTS = new DataComponentDeferredRegister(MekanismExtras.MOD_ID);

    public static final MekanismDeferredHolder<DataComponentType<?>, DataComponentType<ExtraBinTier>> BIN_TIER = DATA_COMPONENTS.simple("tier/bin", builder -> builder.persistent(ExtraBinTier.CODEC).networkSynchronized(ExtraBinTier.STREAM_CODEC));
    public static final MekanismDeferredHolder<DataComponentType<?>, DataComponentType<ExtraEnergyCubeTier>> ENERGY_CUBE_TIER = DATA_COMPONENTS.simple("tier/energy_cube", builder -> builder.persistent(ExtraEnergyCubeTier.CODEC).networkSynchronized(ExtraEnergyCubeTier.STREAM_CODEC));
    public static final MekanismDeferredHolder<DataComponentType<?>, DataComponentType<ExtraChemicalTankTier>> CHEMICAL_TANK_TIER = DATA_COMPONENTS.simple("tier/chemical_tank", builder -> builder.persistent(ExtraChemicalTankTier.CODEC).networkSynchronized(ExtraChemicalTankTier.STREAM_CODEC));
    public static final MekanismDeferredHolder<DataComponentType<?>, DataComponentType<ExtraFluidTankTier>> FLUID_TANK_TIER = DATA_COMPONENTS.simple("tier/fluid_tank", builder -> builder.persistent(ExtraFluidTankTier.CODEC).networkSynchronized(ExtraFluidTankTier.STREAM_CODEC));
    public static final MekanismDeferredHolder<DataComponentType<?>, DataComponentType<ExtraInductionCellTier>> INDUCTION_CELL_TIER = DATA_COMPONENTS.simple("tier/induction_cell", builder -> builder.persistent(ExtraInductionCellTier.CODEC).networkSynchronized(ExtraInductionCellTier.STREAM_CODEC));
    public static final MekanismDeferredHolder<DataComponentType<?>, DataComponentType<ExtraInductionProviderTier>> INDUCTION_PROVIDER_TIER = DATA_COMPONENTS.simple("tier/induction_provider", builder -> builder.persistent(ExtraInductionProviderTier.CODEC).networkSynchronized(ExtraInductionProviderTier.STREAM_CODEC));
    public static final MekanismDeferredHolder<DataComponentType<?>, DataComponentType<ExtraFactoryTier>> FACTORY_TIER = DATA_COMPONENTS.simple("tier/factory", builder -> builder.persistent(ExtraFactoryTier.CODEC).networkSynchronized(ExtraFactoryTier.STREAM_CODEC));
    public static final MekanismDeferredHolder<DataComponentType<?>, DataComponentType<RadioactiveWasteBarrelTier>> WASTE_BARREL_TIER = DATA_COMPONENTS.simple("tier/waste_barrel", builder -> builder.persistent(RadioactiveWasteBarrelTier.CODEC).networkSynchronized(RadioactiveWasteBarrelTier.STREAM_CODEC));
    public static final MekanismDeferredHolder<DataComponentType<?>, DataComponentType<ExtraCableTier>> CABLE_TIER = DATA_COMPONENTS.simple("tier/cable", builder -> builder.persistent(ExtraCableTier.CODEC).networkSynchronized(ExtraCableTier.STREAM_CODEC));
    public static final MekanismDeferredHolder<DataComponentType<?>, DataComponentType<ExtraConductorTier>> CONDUCTOR_TIER = DATA_COMPONENTS.simple("tier/conductor", builder -> builder.persistent(ExtraConductorTier.CODEC).networkSynchronized(ExtraConductorTier.STREAM_CODEC));
    public static final MekanismDeferredHolder<DataComponentType<?>, DataComponentType<ExtraPipeTier>> PIPE_TIER = DATA_COMPONENTS.simple("tier/pipe", builder -> builder.persistent(ExtraPipeTier.CODEC).networkSynchronized(ExtraPipeTier.STREAM_CODEC));
    public static final MekanismDeferredHolder<DataComponentType<?>, DataComponentType<ExtraTubeTier>> TUBE_TIER = DATA_COMPONENTS.simple("tier/tube", builder -> builder.persistent(ExtraTubeTier.CODEC).networkSynchronized(ExtraTubeTier.STREAM_CODEC));
    public static final MekanismDeferredHolder<DataComponentType<?>, DataComponentType<ExtraTransporterTier>> TRANSPORTER_TIER = DATA_COMPONENTS.simple("tier/transporter", builder -> builder.persistent(ExtraTransporterTier.CODEC).networkSynchronized(ExtraTransporterTier.STREAM_CODEC));

    private ExtraDataComponents() {}

    public static void register(IEventBus bus) {
        DATA_COMPONENTS.register(bus);
        bus.addListener(RegisterTooltipAppendersEvent.class, ExtraDataComponents::registerTooltipAppenders);
    }

    private static void registerTooltipAppenders(RegisterTooltipAppendersEvent event) {
        event.registerComponentAppenderBeforeAll(CABLE_TIER, createAppender(CABLE_TIER));
        event.registerComponentAppenderBeforeAll(CONDUCTOR_TIER, createAppender(CONDUCTOR_TIER));
        event.registerComponentAppenderBeforeAll(PIPE_TIER, createAppender(PIPE_TIER));
        event.registerComponentAppenderBeforeAll(TUBE_TIER, createAppender(TUBE_TIER));
        event.registerComponentAppenderBeforeAll(TRANSPORTER_TIER, createAppender(TRANSPORTER_TIER));
        event.registerComponentAppenderBeforeAll(INDUCTION_PROVIDER_TIER, createAppender(INDUCTION_PROVIDER_TIER));
        event.registerComponentAppenderBeforeAll(INDUCTION_CELL_TIER, createAppender(INDUCTION_CELL_TIER));
        event.registerComponentAppenderBeforeAll(ENERGY_CUBE_TIER, createAppender(ENERGY_CUBE_TIER));
        event.registerComponentAppenderBeforeAll(WASTE_BARREL_TIER, createAppender(WASTE_BARREL_TIER));
        event.registerComponentAppenderBeforeAll(CHEMICAL_TANK_TIER, createAppender(CHEMICAL_TANK_TIER));
        event.registerComponentAppenderBeforeAll(FLUID_TANK_TIER, createAppender(FLUID_TANK_TIER));
        event.registerComponentAppenderBeforeAll(BIN_TIER, createAppender(BIN_TIER));
    }

    private static <TYPE extends TooltipProvider> TooltipAppender createAppender(Supplier<DataComponentType<TYPE>> typeSupplier) {
        DataComponentType<TYPE> type = typeSupplier.get();
        return (stack, context, display, _, flag, builder) -> {
            TYPE component = stack.get(type);
            if (component != null && display.shows(type)) {
                component.addToTooltip(context, builder, flag, stack.getComponents());
            }
        };
    }
}
