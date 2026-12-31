package com.jerry.mekextras.client.render.item.block;

import com.jerry.mekextras.common.registries.ExtraDataComponents;
import com.jerry.mekextras.common.tier.ExtraEnergyCubeTier;
import com.jerry.mekextras.common.tier.TierColor;

import mekanism.api.RelativeSide;
import mekanism.client.ModelUtil;
import mekanism.client.model.blockstate.EnergyCubeModel;
import mekanism.client.render.MekanismRenderer;
import mekanism.client.render.item.block.RenderEnergyCubeItem;
import mekanism.client.render.item.block.RenderEnergyCubeItem.CubeState;
import mekanism.common.component.component.AttachedSideConfig;
import mekanism.common.item.block.ItemBlockEnergyCube;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.tile.TileEntityEnergyCube.CubeSideState;
import mekanism.common.tile.component.config.DataType;
import mekanism.common.tile.component.config.IPersistentConfigInfo;

import mekanism.common.util.EnumUtils;
import mekanism.common.util.StorageUtils;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public record RenderExtraEnergyCubeItem(SpecialModelRenderer<CubeState> renderer) implements SpecialModelRenderer<CubeState> {

    @Override
    public void submit(@Nullable CubeState state, PoseStack poseStack, SubmitNodeCollector collector, int light, int overlay, boolean hasFoil, int outlineColor) {
        renderer.submit(state, poseStack, collector, light, overlay, hasFoil, outlineColor);
    }

    @Override
    public void getExtents(Consumer<Vector3fc> output) {
        renderer.getExtents(output);
    }

    @Nullable
    @Override
    public CubeState extractArgument(ItemStack stack) {
        ExtraEnergyCubeTier tier = stack.get(ExtraDataComponents.ENERGY_CUBE_TIER);
        if (tier == null || !(stack.getItem() instanceof BlockItem item)) {
            return null;
        }
        CubeSideState[] sideStates = new CubeSideState[EnumUtils.SIDES.length];
        AttachedSideConfig defaultConfig = ItemBlockEnergyCube.SIDE_CONFIG;
        IPersistentConfigInfo sideConfig = AttachedSideConfig.getStoredConfigInfo(stack, defaultConfig, TransmissionType.ENERGY);
        for (RelativeSide side : EnumUtils.SIDES) {
            DataType dataType = sideConfig.getDataType(side);
            CubeSideState state = CubeSideState.INACTIVE;
            if (dataType != DataType.NONE) {
                state = dataType.canOutput() ? CubeSideState.ACTIVE_LIT : CubeSideState.ACTIVE_UNLIT;
            }
            sideStates[side.ordinal()] = state;
        }

        BlockModelRenderState modelRenderState = new BlockModelRenderState();
        BlockState blockState = item.getBlock().defaultBlockState();
        BlockStateModel blockStateModel = models().getBlockStateModelSet().get(blockState);
        if (blockStateModel instanceof EnergyCubeModel model) {
            List<BlockStateModelPart> parts = modelRenderState.setupModel(ModelUtil.IDENTITY, (model.materialFlags() & BakedQuad.FLAG_TRANSLUCENT) != 0);
            model.collectParts(parts, sideStates);
            modelRenderState.tintLayers().add(TierColor.getPackedColor(tier));
        } else {
            mc().getBlockModelResolver().update(modelRenderState, blockState, ModelUtil.BLOCK_DISPLAY_NO_CONTEXT);
        }

        float ticks = mc().levelRenderer.getTicks() + MekanismRenderer.getPartialTick();
        float energyRatio = (float) StorageUtils.getEnergyRatio(stack);
        return new CubeState(energyRatio > 0 ? TierColor.getPackedColor(tier, energyRatio) : null, ticks, stack.hasFoil(), modelRenderState);
    }

    private static ModelManager models() {
        return mc().getModelManager();
    }

    private static Minecraft mc() {
        return Minecraft.getInstance();
    }

    public static final class Unbaked implements SpecialModelRenderer.Unbaked<CubeState> {

        public static final Unbaked INSTANCE = new Unbaked();
        public static final MapCodec<Unbaked> MAP_CODEC = MapCodec.unit(INSTANCE);

        @Override
        public SpecialModelRenderer<CubeState> bake(BakingContext context) {
            return new RenderExtraEnergyCubeItem(Objects.requireNonNull(RenderEnergyCubeItem.Unbaked.INSTANCE.bake(context)));
        }

        @Override
        public MapCodec<Unbaked> type() {
            return MAP_CODEC;
        }
    }
}
