package com.jerry.mekextras.common.tags;

import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

/// A block tag and the item tag that shares its name.
public record BlockItemTag(TagKey<Block> block, TagKey<Item> item) {

    public static BlockItemTag create(Identifier name) {
        return new BlockItemTag(BlockTags.create(name), ItemTags.create(name));
    }
}
