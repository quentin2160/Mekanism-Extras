package com.jerry.mekextras.client.registries;

import com.jerry.mekextras.client.render.tileentity.RenderExtraBin;
import com.jerry.mekextras.client.render.tileentity.RenderExtraEnergyCube;
import com.jerry.mekextras.client.render.tileentity.RenderExtraFluidTank;
import com.jerry.mekextras.common.registries.ExtraTileEntityTypes;

import mekanism.client.ClientRegistrationUtil;
import mekanism.client.render.transmitter.RenderLogisticalTransporter;
import mekanism.client.render.transmitter.RenderMechanicalPipe;
import mekanism.client.render.transmitter.RenderPressurizedTube;
import mekanism.client.render.transmitter.RenderThermodynamicConductor;
import mekanism.client.render.transmitter.RenderUniversalCable;
import mekanism.client.render.transmitter.TransmitterRenderState.TransporterRenderState;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;

public class ExtraBlockEntityRenderers {

    private ExtraBlockEntityRenderers() {}

    public static void register(EntityRenderersEvent.RegisterRenderers event) {
        ClientRegistrationUtil.bindTileEntityRenderer(event, RenderExtraBin::new,
                ExtraTileEntityTypes.ABSOLUTE_BIN, ExtraTileEntityTypes.SUPREME_BIN, ExtraTileEntityTypes.COSMIC_BIN, ExtraTileEntityTypes.INFINITE_BIN);
        ClientRegistrationUtil.bindTileEntityRenderer(event, RenderExtraEnergyCube::new,
                ExtraTileEntityTypes.ABSOLUTE_ENERGY_CUBE, ExtraTileEntityTypes.SUPREME_ENERGY_CUBE, ExtraTileEntityTypes.COSMIC_ENERGY_CUBE, ExtraTileEntityTypes.INFINITE_ENERGY_CUBE);
        ClientRegistrationUtil.bindTileEntityRenderer(event, RenderExtraFluidTank::new,
                ExtraTileEntityTypes.ABSOLUTE_FLUID_TANK, ExtraTileEntityTypes.SUPREME_FLUID_TANK, ExtraTileEntityTypes.COSMIC_FLUID_TANK, ExtraTileEntityTypes.INFINITE_FLUID_TANK);
        ClientRegistrationUtil.bindTileEntityRenderer(event, context -> new RenderLogisticalTransporter<>(context, TransporterRenderState::new),
                ExtraTileEntityTypes.ABSOLUTE_LOGISTICAL_TRANSPORTER, ExtraTileEntityTypes.SUPREME_LOGISTICAL_TRANSPORTER, ExtraTileEntityTypes.COSMIC_LOGISTICAL_TRANSPORTER, ExtraTileEntityTypes.INFINITE_LOGISTICAL_TRANSPORTER);
        ClientRegistrationUtil.bindTileEntityRenderer(event, RenderMechanicalPipe::new,
                ExtraTileEntityTypes.ABSOLUTE_MECHANICAL_PIPE, ExtraTileEntityTypes.SUPREME_MECHANICAL_PIPE, ExtraTileEntityTypes.COSMIC_MECHANICAL_PIPE, ExtraTileEntityTypes.INFINITE_MECHANICAL_PIPE);
        ClientRegistrationUtil.bindTileEntityRenderer(event, RenderPressurizedTube::new,
                ExtraTileEntityTypes.ABSOLUTE_PRESSURIZED_TUBE, ExtraTileEntityTypes.SUPREME_PRESSURIZED_TUBE, ExtraTileEntityTypes.COSMIC_PRESSURIZED_TUBE, ExtraTileEntityTypes.INFINITE_PRESSURIZED_TUBE);
        ClientRegistrationUtil.bindTileEntityRenderer(event, RenderUniversalCable::new,
                ExtraTileEntityTypes.ABSOLUTE_UNIVERSAL_CABLE, ExtraTileEntityTypes.SUPREME_UNIVERSAL_CABLE, ExtraTileEntityTypes.COSMIC_UNIVERSAL_CABLE, ExtraTileEntityTypes.INFINITE_UNIVERSAL_CABLE);
        ClientRegistrationUtil.bindTileEntityRenderer(event, RenderThermodynamicConductor::new,
                ExtraTileEntityTypes.ABSOLUTE_THERMODYNAMIC_CONDUCTOR, ExtraTileEntityTypes.SUPREME_THERMODYNAMIC_CONDUCTOR, ExtraTileEntityTypes.COSMIC_THERMODYNAMIC_CONDUCTOR, ExtraTileEntityTypes.INFINITE_THERMODYNAMIC_CONDUCTOR);
    }
}
