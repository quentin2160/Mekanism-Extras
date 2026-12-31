package com.jerry.mekextras.common.item;

import com.jerry.mekextras.common.tier.ExtraQIODriveTier;

import mekanism.api.text.EnumColor;
import mekanism.common.MekanismLang;
import mekanism.common.component.qio.DriveContents;
import mekanism.common.component.qio.DriveMetadata;
import mekanism.common.content.qio.IQIODriveItem;
import mekanism.common.registries.MekanismDataComponents;
import mekanism.common.util.text.TextUtils;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;

public class ItemExtraQIODrive extends Item implements IQIODriveItem {

    private final ExtraQIODriveTier tier;

    public ItemExtraQIODrive(ExtraQIODriveTier tier, Properties properties) {
        super(properties.stacksTo(1)
                .component(MekanismDataComponents.DRIVE_METADATA, DriveMetadata.EMPTY)
                .component(MekanismDataComponents.DRIVE_CONTENTS, DriveContents.EMPTY));
        this.tier = tier;
    }

    @Override
    @Deprecated
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltipAdder, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltipDisplay, tooltipAdder, flag);
        DriveMetadata meta = stack.getOrDefault(MekanismDataComponents.DRIVE_METADATA, DriveMetadata.EMPTY);
        tooltipAdder.accept(MekanismLang.QIO_ITEMS_DETAIL.translateColored(EnumColor.GRAY, EnumColor.INDIGO, TextUtils.format(meta.count()), TextUtils.format(getCountCapacity())));
        tooltipAdder.accept(MekanismLang.QIO_TYPES_DETAIL.translateColored(EnumColor.GRAY, EnumColor.INDIGO, TextUtils.format(meta.types()), TextUtils.format(getTypeCapacity())));
    }

    @Override
    public Component getName(ItemStack stack) {
        return super.getName(stack).copy().withStyle(style -> style.withColor(tier.getAdvanceTier().getTextColor()));
    }

    @Override
    public long getCountCapacity() {
        return tier.getCount();
    }

    @Override
    public int getTypeCapacity() {
        return tier.getTypes();
    }
}
