package dev.javamoding.fishingmastersmod.networking;

import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraft.resources.ResourceLocation;
import dev.javamoding.fishingmastersmod.FishingMastersMod; // ← 실제 Mod 메인 클래스
import dev.javamoding.fishingmastersmod.networking.packet.EndMinigamePacket;

public class ModNetworking {
    private static final String PROTOCOL_VERSION = "1";
    public static SimpleChannel CHANNEL;
    private static int packetId = 0;

    public static void register() {
        CHANNEL = NetworkRegistry.newSimpleChannel(
                new ResourceLocation(FishingMastersMod.MODID, "main"),
                () -> PROTOCOL_VERSION,
                PROTOCOL_VERSION::equals,
                PROTOCOL_VERSION::equals
        );

        CHANNEL.registerMessage(packetId++,
                EndMinigamePacket.class,
                EndMinigamePacket::encode,
                EndMinigamePacket::new,
                EndMinigamePacket::handle
        );
    }

    public static void sendToServer(Object packet) {
        CHANNEL.sendToServer(packet);
    }
}