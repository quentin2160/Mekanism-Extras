package com.jerry.mekextras.common.resource;

import com.jerry.mekextras.common.resource.ore.ExtraOreType;
import com.jerry.mekextras.common.tags.BlockItemTag;
import com.jerry.mekextras.common.tags.MekanismExtrasTags.BlockItems;

import mekanism.common.resource.IResource;
import mekanism.common.resource.ResourceType;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;

import java.util.List;
import java.util.function.Supplier;

public enum ExtrasResource implements IResource {

    NAQUADAH("naquadah", 0x051602, () -> BlockItems.ORES.get(ExtraOreType.NAQUADAH), BlockExtraResourceInfo.NAQUADAH, BlockExtraResourceInfo.RAW_NAQUADAH);

    /// Cached value of [ExtrasResource#values()].
    @Unmodifiable
    public static final List<ExtrasResource> VALUES = List.of(values());

    private final String name;
    private final int tint;
    // OreType initializes ExtraResource while adding the naquadah ore.
    private final Supplier<BlockItemTag> oreTag;
    private final boolean isVanilla;
    private final BlockExtraResourceInfo resourceBlockInfo;
    private final BlockExtraResourceInfo rawResourceBlockInfo;

    ExtrasResource(String name, int tint, BlockItemTag oreTag) {
        this(name, tint, () -> oreTag, true, null, null);
    }

    ExtrasResource(String name, int tint, Supplier<BlockItemTag> oreTag, BlockExtraResourceInfo resourceBlockInfo, BlockExtraResourceInfo rawResourceBlockInfo) {
        this(name, tint, oreTag, false, resourceBlockInfo, rawResourceBlockInfo);
    }

    ExtrasResource(String name, int tint, Supplier<BlockItemTag> oreTag, boolean isVanilla, BlockExtraResourceInfo resourceBlockInfo, BlockExtraResourceInfo rawResourceBlockInfo) {
        this.name = name;
        this.tint = tint;
        this.oreTag = oreTag;
        this.isVanilla = isVanilla;
        this.resourceBlockInfo = resourceBlockInfo;
        this.rawResourceBlockInfo = rawResourceBlockInfo;
    }

    @Override
    public String getRegistrySuffix() {
        return name;
    }

    public int getTint() {
        return tint;
    }

    public TagKey<Item> getOreTag() {
        return oreTag.get().item();
    }

    // 非富集且不是原版或不是锭、粗矿和粒
    public boolean has(ResourceType type) {
        return type != ResourceType.ENRICHED && (!isVanilla || !type.isVanilla());
    }

    public boolean isVanilla() {
        return isVanilla;
    }

    @Nullable
    public BlockExtraResourceInfo getResourceBlockInfo() {
        return resourceBlockInfo;
    }

    @Nullable
    public BlockExtraResourceInfo getRawResourceBlockInfo() {
        return rawResourceBlockInfo;
    }
}
