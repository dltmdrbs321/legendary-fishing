package dev.javamoding.fishingmastersmod.events;

import dev.javamoding.fishingmastersmod.FishingMastersMod;
import dev.javamoding.fishingmastersmod.client.FishingHudOverlay;
import dev.javamoding.fishingmastersmod.client.model.SeaShellModel;
import dev.javamoding.fishingmastersmod.client.renderer.ChairRenderer;
import dev.javamoding.fishingmastersmod.client.renderer.SeaShellRenderer;
import dev.javamoding.fishingmastersmod.init.EntityInit;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = FishingMastersMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(EntityInit.SEASHELL.get(), SeaShellRenderer::new);
        event.registerEntityRenderer(EntityInit.CHAIR.get(), ChairRenderer::new);
    }
    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event){
        event.registerLayerDefinition(SeaShellModel.LAYER_LOCATION, SeaShellModel::createBodyLayer);

    }

    @SubscribeEvent
    public static void registerGuiOverlays(RegisterGuiOverlaysEvent event) {
        event.registerAboveAll("fishing_gauge", FishingHudOverlay.HUD_GAUGE);
    }

}
