package com.jerry.mekextras.client.render.tileentity;

import com.jerry.mekextras.common.inventory.slot.ExtraBinInventorySlot;
import com.jerry.mekextras.common.tile.TileEntityExtraBin;
import mekanism.api.text.EnumColor;
import mekanism.api.text.TextComponentUtil;
import mekanism.client.render.tileentity.MekanismTileEntityRenderer;
import mekanism.client.render.tileentity.RenderBin;
import mekanism.client.render.tileentity.RenderBin.BinRenderState;
import mekanism.common.util.WorldUtils;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider.Context;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.PoseStack;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import com.google.common.primitives.Ints;
import com.mojang.math.Axis;
import mekanism.common.MekanismLang;
import mekanism.common.base.ProfilerConstants;
import mekanism.common.tier.BinTier;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.util.CommonColors;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import org.joml.Matrix3f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class RenderExtraBin extends MekanismTileEntityRenderer<TileEntityExtraBin, BinRenderState> {

    private final ItemModelResolver itemModelResolver;
    private final RenderBin renderer;

    public RenderExtraBin(Context context) {
        super(context);
        this.renderer = new RenderBin(context);
        this.itemModelResolver = context.itemModelResolver();
    }

    @Override
    public BinRenderState createRenderState() {
        return new BinRenderState();
    }

    @Override
    public void extractRenderState(TileEntityExtraBin bin, BinRenderState state, float partialTick, Vec3 cameraPosition, @Nullable CrumblingOverlay breakProgress) {
        super.extractRenderState(bin, state, partialTick, cameraPosition, breakProgress);
        Level level = bin.getLevel();
        ExtraBinInventorySlot binSlot = bin.getBinSlot();
        if (level != null && (!binSlot.isEmpty() || binSlot.isLocked())) {
            state.facing = bin.getDirection();
            // position of the block covering the front side
            BlockPos coverPos = state.blockPos.relative(state.facing);
            // if the bin has an item stack and the face isn't covered by a solid side
            Optional<BlockState> blockState = WorldUtils.getBlockState(level, coverPos);
            if (blockState.isEmpty() || !blockState.get().canOcclude() || !blockState.get().isFaceSturdy(level, coverPos, state.facing.getOpposite())) {
                // Calculate lighting based on the light at the block the bin is facing
                state.lightCoords = LevelRenderer.getLightCoords(level, coverPos);
                // Copy from how the campfire renderer calculates the seed
                int seed = (int) state.blockPos.asLong();
                this.itemModelResolver.updateForTopItem(state.item, binSlot.getBinItemType().toStack(), ItemDisplayContext.GUI, level, null, seed);
                state.displayCount = TextComponentUtil.build(binSlot.isLocked() ? EnumColor.AQUA : EnumColor.WHITE, binSlot.amountAsInt());
            } else {
                // but we should see if we can just put some of this stuff in the should render?
                state.facing = null;
            }
        }
    }

    @Override
    public void submit(BinRenderState state, PoseStack poseStack, SubmitNodeCollector nodeCollector, CameraRenderState camera) {
        renderer.submit(state, poseStack, nodeCollector, camera);
    }

    @Override
    protected String getProfilerSection() {
        return ProfilerConstants.BIN;
    }
}
