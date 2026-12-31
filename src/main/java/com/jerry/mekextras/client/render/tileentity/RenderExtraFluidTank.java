package com.jerry.mekextras.client.render.tileentity;

import com.jerry.mekextras.common.tile.TileEntityExtraFluidTank;
import mekanism.client.render.MekanismRenderer;
import mekanism.client.render.MekanismRenderer.FluidTextureType;
import mekanism.client.render.tileentity.MekanismTileEntityRenderer;
import mekanism.client.render.tileentity.RenderFluidTank;
import mekanism.client.render.tileentity.RenderFluidTank.FluidTankRenderState;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import com.mojang.blaze3d.vertex.PoseStack;
import org.jspecify.annotations.Nullable;
import mekanism.client.render.ModelRenderer;
import mekanism.client.render.RenderResizableCuboid;
import mekanism.common.base.ProfilerConstants;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.CommonColors;

public class RenderExtraFluidTank extends MekanismTileEntityRenderer<TileEntityExtraFluidTank, FluidTankRenderState> {

    private final RenderFluidTank renderer;

    public RenderExtraFluidTank(BlockEntityRendererProvider.Context context) {
        super(context);
        renderer = new RenderFluidTank(context);
    }

    @Override
    public FluidTankRenderState createRenderState() {
        return new FluidTankRenderState();
    }

    @Override
    public void extractRenderState(TileEntityExtraFluidTank tank, FluidTankRenderState state, float partialTick, Vec3 cameraPosition, @Nullable CrumblingOverlay breakProgress) {
        super.extractRenderState(tank, state, partialTick, cameraPosition, breakProgress);
        FluidResource fluid = tank.fluidTank.resource();
        state.fluidScale = fluid.isEmpty() ? 0 : tank.prevScale;
        state.fluidTint = MekanismRenderer.getColorARGB(fluid, state.fluidScale);
        state.fluidGlow = MekanismRenderer.calculateGlowLight(state.lightCoords, fluid);
        boolean gaseous = MekanismUtils.lighterThanAirGas(fluid);
        state.contentsMaxY = state.fluidScale > 0 ? RenderFluidTank.contentsMaxY(state.fluidScale, gaseous) : 0;
        state.fluidTexture = fluid.isEmpty() ? null : MekanismRenderer.getSinglePicker(MekanismRenderer.getFluidTexture(fluid, FluidTextureType.STILL));

        FluidResource valveFluid = tank.getValveFluid();
        // If it is lighter than air we don't need to render the valve
        if (!valveFluid.isEmpty() && !gaseous) {
            state.valveMinY = RenderFluidTank.valveMinY(state.fluidScale);
            state.valveTint = MekanismRenderer.getColorARGB(valveFluid);
            state.valveGlow = MekanismRenderer.calculateGlowLight(state.lightCoords, valveFluid);
            state.valveFluidTexture = MekanismRenderer.getValveTexture(valveFluid);
        } else {
            state.valveFluidTexture = null;
        }
    }

    @Override
    public void submit(FluidTankRenderState state, PoseStack poseStack, SubmitNodeCollector nodeCollector, CameraRenderState camera) {
        renderer.submit(state, poseStack, nodeCollector, camera);
    }

    @Override
    protected String getProfilerSection() {
        return ProfilerConstants.FLUID_TANK;
    }
}
