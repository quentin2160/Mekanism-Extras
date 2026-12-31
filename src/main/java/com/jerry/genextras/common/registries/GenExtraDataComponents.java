package com.jerry.genextras.common.registries;

import com.jerry.mekextras.MekanismExtras;

import com.jerry.genextras.common.content.naquadah.NaquadahReactorMultiblockData;
import com.jerry.genextras.common.tile.naquadah.TileEntityNaquadahReactorLogicAdapter.NaquadahReactorLogic;

import mekanism.api.text.EnumColor;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.registration.MekanismDeferredHolder;
import mekanism.common.registration.impl.DataComponentDeferredRegister;
import mekanism.generators.common.GeneratorsLang;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.util.Unit;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.RegisterTooltipAppendersEvent;

public class GenExtraDataComponents {

    private GenExtraDataComponents() {}

    public static final DataComponentDeferredRegister GEN_EXTRA_DATA_COMPONENTS = new DataComponentDeferredRegister(MekanismExtras.MOD_ID);

    public static final MekanismDeferredHolder<DataComponentType<?>, DataComponentType<NaquadahReactorLogic>> NAQUADAH_LOGIC_TYPE = GEN_EXTRA_DATA_COMPONENTS.simple("naquadah_logic",
            builder -> builder.persistent(NaquadahReactorLogic.CODEC)
                    .networkSynchronized(NaquadahReactorLogic.STREAM_CODEC));
    public static final MekanismDeferredHolder<DataComponentType<?>, DataComponentType<Unit>> NAQUADAH_REACTION_STARTER = GEN_EXTRA_DATA_COMPONENTS.simple("naquadah_reaction_starter",
            builder -> builder.persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC));

    public static void register(IEventBus modEventBus) {
        GEN_EXTRA_DATA_COMPONENTS.register(modEventBus);
        modEventBus.addListener(RegisterTooltipAppendersEvent.class, GenExtraDataComponents::registerTooltipAppenders);
    }

    private static void registerTooltipAppenders(RegisterTooltipAppendersEvent event) {
        event.registerComponentAppenderBeforeAll(NAQUADAH_REACTION_STARTER, (stack, _, display, _, _, builder) -> {
            if (!stack.has(NAQUADAH_REACTION_STARTER) || !display.shows(NAQUADAH_REACTION_STARTER.get())) {
                return;
            }
            if (NaquadahReactorMultiblockData.isReadyForReaction(Capabilities.CHEMICAL.getQueryOnlyCapability(stack))) {
                builder.accept(GeneratorsLang.READY_FOR_REACTION.translateColored(EnumColor.DARK_GREEN));
            } else {
                builder.accept(GeneratorsLang.INSUFFICIENT_FUEL.translateColored(EnumColor.DARK_RED));
            }
        });
    }
}
