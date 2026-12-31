package com.jerry.mekextras.common.item.block;

import com.jerry.mekextras.common.block.attribute.ExtraAttribute;
import com.jerry.mekextras.common.block.basic.BlockExtraBin;
import com.jerry.mekextras.common.registries.ExtraDataComponents;
import com.jerry.mekextras.common.tier.ExtraBinTier;
import mekanism.common.component.LockData;
import mekanism.common.item.interfaces.IDroppableContents.IDroppableAttachmentContents;
import mekanism.common.registries.MekanismDataComponents;
import mekanism.common.util.InventoryUtils;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.component.TooltipDisplay;
import net.neoforged.neoforge.transfer.item.ItemResource;
import java.util.function.Consumer;
import mekanism.api.resource.LargeResourceStack;
import mekanism.api.text.EnumColor;
import mekanism.common.MekanismLang;
import mekanism.common.component.containers.type.ContainerType;
import mekanism.common.util.text.TextUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.neoforge.transfer.access.ItemAccess;

public class ItemBlockExtraBin extends ItemBlockExtraTooltip<BlockExtraBin> implements IDroppableAttachmentContents {


    public ItemBlockExtraBin(BlockExtraBin block, Item.Properties properties) {
        ExtraBinTier tier = ExtraAttribute.getAdvancedTierNN(block, ExtraBinTier.class);
        super(block, false, tier.getAdvanceTier(), properties
                .component(ExtraDataComponents.BIN_TIER, tier)
                .component(MekanismDataComponents.LOCK, LockData.EMPTY));
    }

    @Override
    public boolean canContentsDrop(ItemResource itemType) {
        return true;
    }
}
