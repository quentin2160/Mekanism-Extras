package com.jerry.mekextras.client.registries;

import com.jerry.mekextras.client.gui.GuiExtraChemicalTank;
import com.jerry.mekextras.client.gui.GuiExtraEnergyCube;
import com.jerry.mekextras.client.gui.GuiExtraFluidTank;
import com.jerry.mekextras.client.gui.GuiReinforcedInductionMatrix;
import com.jerry.mekextras.client.gui.GuiReinforcedMatrixStats;
import com.jerry.mekextras.client.gui.machine.GuiAdvanceElectricPump;
import com.jerry.mekextras.client.gui.machine.GuiExtraFactory;
import com.jerry.mekextras.common.registries.ExtraContainerTypes;

import mekanism.client.ClientRegistrationUtil;

import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

public class ExtraMenuScreens {

    private ExtraMenuScreens() {}

    public static void register(RegisterMenuScreensEvent event) {
        ClientRegistrationUtil.registerScreen(event, ExtraContainerTypes.ADVANCE_ELECTRIC_PUMP, GuiAdvanceElectricPump::new);
        ClientRegistrationUtil.registerScreen(event, ExtraContainerTypes.EXTRA_ENERGY_CUBE, GuiExtraEnergyCube::new);
        ClientRegistrationUtil.registerScreen(event, ExtraContainerTypes.EXTRA_FLUID_TANK, GuiExtraFluidTank::new);
        ClientRegistrationUtil.registerScreen(event, ExtraContainerTypes.EXTRA_CHEMICAL_TANK, GuiExtraChemicalTank::new);
        ClientRegistrationUtil.registerScreen(event, ExtraContainerTypes.FACTORY, GuiExtraFactory::new);
        ClientRegistrationUtil.registerScreen(event, ExtraContainerTypes.REINFORCED_INDUCTION_MATRIX, GuiReinforcedInductionMatrix::new);
        ClientRegistrationUtil.registerScreen(event, ExtraContainerTypes.REINFORCED_MATRIX_STATS, GuiReinforcedMatrixStats::new);
        // The Advanced Factory and More Machine screens depend on a 26.1.2 release of More Machine.
    }
}
