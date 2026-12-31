package com.jerry.mekextras.client;

import com.jerry.mekextras.MekanismExtras;
import com.jerry.mekextras.client.registries.ExtraBlockEntityRenderers;
import com.jerry.mekextras.client.registries.ExtraMenuScreens;
import com.jerry.mekextras.client.render.item.block.RenderExtraEnergyCubeItem;
import com.jerry.mekextras.common.ExtrasLang;

import com.jerry.genextras.client.registries.GenExtraBlockEntityRenderers;
import com.jerry.genextras.client.registries.GenExtraMenuScreens;

import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack.Position;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RegisterSpecialModelRendererEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.event.AddPackFindersEvent;

@Mod(value = MekanismExtras.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = MekanismExtras.MOD_ID, value = Dist.CLIENT)
public class MekanismExtrasClient {

    public MekanismExtrasClient(ModContainer modContainer, IEventBus modEventBus) {
        modEventBus.addListener(EntityRenderersEvent.RegisterRenderers.class, ExtraBlockEntityRenderers::register);
        modEventBus.addListener(RegisterMenuScreensEvent.class, ExtraMenuScreens::register);
        modEventBus.addListener(RegisterSpecialModelRendererEvent.class, event -> event.register(MekanismExtras.rl("energy_cube"), RenderExtraEnergyCubeItem.Unbaked.MAP_CODEC));
        if (MekanismExtras.hooks.mekanismGenerators.isLoaded()) {
            modEventBus.addListener(EntityRenderersEvent.RegisterRenderers.class, GenExtraBlockEntityRenderers::register);
            modEventBus.addListener(RegisterMenuScreensEvent.class, GenExtraMenuScreens::register);
        }
        // 注册neoforge自带的配置页面
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        modEventBus.addListener(MekanismExtrasClient::initResourcePackFinder);
    }

    private static void initResourcePackFinder(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            event.addPackFinders(
                    MekanismExtras.rl("stop_flashing"),
                    PackType.CLIENT_RESOURCES,
                    Component.translatable(ExtrasLang.STOP_FLASHING.getTranslationKey()),
                    PackSource.BUILT_IN,
                    false,
                    Position.TOP);
        }
    }
}
