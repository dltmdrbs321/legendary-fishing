package dev.javamoding.fishingmastersmod.events;

import dev.javamoding.fishingmastersmod.FishingMastersMod;
import dev.javamoding.fishingmastersmod.client.FishingHudOverlay;
<<<<<<< HEAD
=======

>>>>>>> a443917e72cbac69ea8ffa295b33e396e25e00e4
import dev.javamoding.fishingmastersmod.client.renderer.ChairRenderer;
import dev.javamoding.fishingmastersmod.init.EntityInit;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = FishingMastersMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {

    @SubscribeEvent
    public static void registerGuiOverlays(RegisterGuiOverlaysEvent event) {
        event.registerAboveAll("fishing_gauge", FishingHudOverlay.HUD_GAUGE);
    }

}
