package dev.astroforge.client;

import dev.astroforge.Astroforge;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;

@EventBusSubscriber(modid = Astroforge.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class AstroforgeClient {
    @SubscribeEvent
    public static void registerAdditionalModels(ModelEvent.RegisterAdditional event) {
        event.register(PhysicsAssemblerRenderer.LEVER_MODEL);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(Astroforge.PHYSICS_ASSEMBLER_BE.get(), PhysicsAssemblerRenderer::new);
    }
}
