package com.jerry.mekextras.client.render.tileentity;

import com.jerry.mekextras.common.tier.TierColor;
import com.jerry.mekextras.common.tile.TileEntityExtraEnergyCube;
import mekanism.client.render.tileentity.MekanismTileEntityRenderer;
import mekanism.client.render.tileentity.RenderEnergyCube;
import mekanism.client.render.tileentity.RenderEnergyCube.EnergyCubeRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.PoseStack;
import org.jspecify.annotations.Nullable;
import com.mojang.math.Axis;
import mekanism.client.model.ModelEnergyCore;
import mekanism.common.Mekanism;
import mekanism.common.base.ProfilerConstants;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.ARGB;
import net.minecraft.util.CommonColors;
import net.minecraft.util.LightCoordsUtil;
import org.joml.Vector3f;

public class RenderExtraEnergyCube extends MekanismTileEntityRenderer<TileEntityExtraEnergyCube, EnergyCubeRenderState> {

    private final RenderEnergyCube renderer;

    public RenderExtraEnergyCube(BlockEntityRendererProvider.Context context) {
        super(context);
        renderer = new RenderEnergyCube(context);
    }

    @Override
    public EnergyCubeRenderState createRenderState() {
        return new EnergyCubeRenderState();
    }

    @Override
    public void extractRenderState(TileEntityExtraEnergyCube cube, EnergyCubeRenderState state, float partialTick, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        super.extractRenderState(cube, state, partialTick, cameraPosition, breakProgress);
        state.coreTint = TierColor.getPackedColor(cube.getAdvanceTier(), cube.getEnergyScale());
        state.ticks = cube.getGameTime() + partialTick;
    }

    @Override
    public void submit(EnergyCubeRenderState state, PoseStack poseStack, SubmitNodeCollector nodeCollector, CameraRenderState camera) {
        renderer.submit(state, poseStack, nodeCollector, camera);
    }

    @Override
    protected String getProfilerSection() {
        return ProfilerConstants.ENERGY_CUBE;
    }

    @Override
    public boolean shouldRender(TileEntityExtraEnergyCube tile, Vec3 camera) {
        return tile.getEnergyScale() > 0 && super.shouldRender(tile, camera);
    }
}
