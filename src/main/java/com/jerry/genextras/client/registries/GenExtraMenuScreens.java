package com.jerry.genextras.client.registries;

import com.jerry.genextras.client.gui.GuiNaquadahReactorController;
import com.jerry.genextras.client.gui.GuiNaquadahReactorFuel;
import com.jerry.genextras.client.gui.GuiNaquadahReactorHeat;
import com.jerry.genextras.client.gui.GuiNaquadahReactorLogicAdapter;
import com.jerry.genextras.client.gui.GuiNaquadahReactorStats;
import com.jerry.genextras.common.registries.GenExtraContainerTypes;

import mekanism.client.ClientRegistrationUtil;

import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

public class GenExtraMenuScreens {

    private GenExtraMenuScreens() {}

    public static void register(RegisterMenuScreensEvent event) {
        ClientRegistrationUtil.registerScreen(event, GenExtraContainerTypes.NAQUADAH_REACTOR_CONTROLLER, GuiNaquadahReactorController::new);
        ClientRegistrationUtil.registerScreen(event, GenExtraContainerTypes.NAQUADAH_REACTOR_FUEL, GuiNaquadahReactorFuel::new);
        ClientRegistrationUtil.registerScreen(event, GenExtraContainerTypes.NAQUADAH_REACTOR_HEAT, GuiNaquadahReactorHeat::new);
        ClientRegistrationUtil.registerScreen(event, GenExtraContainerTypes.NAQUADAH_REACTOR_LOGIC_ADAPTER, GuiNaquadahReactorLogicAdapter::new);
        ClientRegistrationUtil.registerScreen(event, GenExtraContainerTypes.NAQUADAH_REACTOR_STATS, GuiNaquadahReactorStats::new);
    }
}
