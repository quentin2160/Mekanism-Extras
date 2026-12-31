package com.jerry.genextras.client.gui.element;

import com.jerry.mekextras.common.network.to_server.button.ExtraPacketTileButtonPress;
import com.jerry.mekextras.common.network.to_server.button.ExtraPacketTileButtonPress.ClickedTileButton;
import com.jerry.genextras.client.gui.element.GuiNaquadahReactorTab.NaquadahReactorTab;
import com.jerry.genextras.common.tile.naquadah.TileEntityNaquadahReactorController;
import mekanism.api.text.ILangEntry;
import mekanism.client.SpecialColors;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.tab.GuiTabElementType;
import mekanism.client.gui.element.tab.TabType;
import mekanism.client.render.lib.ColorAtlas.ColorRegistryObject;
import mekanism.common.Mekanism;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.network.PacketUtils;
import mekanism.generators.client.GeneratorsSpecialColors;
import mekanism.generators.common.GeneratorsLang;
import mekanism.generators.common.MekanismGenerators;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.MekanismUtils.ResourceType;
import mekanism.generators.client.gui.element.GuiFusionReactorTab.FusionReactorTab;
import mekanism.generators.common.network.to_server.PacketGeneratorsTileButtonPress.ClickedGeneratorsTileButton;

public class GuiNaquadahReactorTab extends GuiTabElementType<TileEntityNaquadahReactorController, NaquadahReactorTab> {

    public GuiNaquadahReactorTab(IGuiWrapper gui, TileEntityNaquadahReactorController tile, NaquadahReactorTab type) {
        super(gui, tile, type);
    }

    public enum NaquadahReactorTab implements TabType<TileEntityNaquadahReactorController> {

        HEAT(MekanismUtils.getResource(ResourceType.GUI, "heat.png"), GeneratorsLang.HEAT_TAB, 6, ClickedTileButton.TAB_HEAT, GeneratorsSpecialColors.TAB_MULTIBLOCK_HEAT),
        FUEL(MekanismGenerators.rl(ResourceType.GUI.getPrefix() + "fuel.png"), GeneratorsLang.FUEL_TAB, 34, ClickedTileButton.TAB_FUEL, GeneratorsSpecialColors.TAB_MULTIBLOCK_FUEL),
        STAT(MekanismUtils.getResource(ResourceType.GUI, "stats.png"), GeneratorsLang.STATS_TAB, 62, ClickedTileButton.TAB_STATS, SpecialColors.TAB_MULTIBLOCK_STATS);

        private final ClickedTileButton button;
        private final ColorRegistryObject colorRO;
        private final ILangEntry description;
        private final Identifier path;
        private final int yPos;

        NaquadahReactorTab(Identifier path, ILangEntry description, int y, ClickedTileButton button, ColorRegistryObject colorRO) {
            this.path = path;
            this.description = description;
            this.yPos = y;
            this.button = button;
            this.colorRO = colorRO;
        }

        @Override
        public Identifier getResource() {
            return path;
        }

        @Override
        public void onClick(TileEntityNaquadahReactorController tile) {
            PacketUtils.sendToServer(new ExtraPacketTileButtonPress(button, tile.getBlockPos()));
        }

        @Override
        public Component getDescription() {
            return description.translate();
        }

        @Override
        public int getYPos() {
            return yPos;
        }

        @Override
        public ColorRegistryObject getTabColor() {
            return colorRO;
        }
    }
}
