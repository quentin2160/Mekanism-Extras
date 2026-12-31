package com.jerry.genextras.client.registries;

import com.jerry.genextras.client.render.RenderNaquadahReactor;
import com.jerry.genextras.common.registries.GenExtraTileEntityTypes;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;

public class GenExtraBlockEntityRenderers {

    private GenExtraBlockEntityRenderers() {}

    public static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(GenExtraTileEntityTypes.NAQUADAH_REACTOR_CONTROLLER.get(), RenderNaquadahReactor::new);
    }
}
