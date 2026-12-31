package com.jerry.genextras.common.item;

import com.jerry.mekextras.common.registries.ExtraChemicals;
import com.jerry.genextras.common.registries.GenExtraDataComponents;
import mekanism.api.chemical.Chemical;
import mekanism.common.component.containers.type.ContainerType;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Unit;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import java.util.function.Consumer;
import mekanism.api.chemical.ChemicalResource;
import mekanism.api.text.EnumColor;
import mekanism.common.MekanismLang;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.registration.impl.CreativeTabDeferredRegister.ICustomCreativeTabContents;
import mekanism.common.util.StorageUtils;
import mekanism.generators.common.GeneratorsLang;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.neoforged.neoforge.transfer.ResourceHandler;

public class ItemNaquadahHohlraum extends Item implements ICustomCreativeTabContents {

    public ItemNaquadahHohlraum(Properties properties) {
        super(properties.stacksTo(1).component(GenExtraDataComponents.NAQUADAH_REACTION_STARTER, Unit.INSTANCE));
    }

    @Override
    @Deprecated
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltipAdder, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltipDisplay, tooltipAdder, flag);
        ResourceHandler<ChemicalResource> handler = Capabilities.CHEMICAL.getQueryOnlyCapability(stack);
        if (handler != null && handler.size() > 0) {
            ChemicalResource storedChemical = handler.getResource(0);
            if (!storedChemical.isEmpty()) {
                tooltipAdder.accept(MekanismLang.STORED.translate(storedChemical, handler.getAmountAsLong(0)));
                return;
            }
        }
        tooltipAdder.accept(MekanismLang.NO_CHEMICAL.translate());
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return StorageUtils.isBarVisible(stack);
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return StorageUtils.getBarWidth(stack);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return ContainerType.CHEMICAL.getRGBDurabilityForDisplay(stack);
    }

    @Override
    public void addItems(Holder<Item> item, Consumer<ItemStack> tabOutput) {
        tabOutput.accept(ContainerType.CHEMICAL.getFilledVariant(item, ExtraChemicals.NAQUADAH_URANIUM_FUEL, null));
    }
}
