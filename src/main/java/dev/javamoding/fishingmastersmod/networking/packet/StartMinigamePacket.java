package dev.javamoding.fishingmastersmod.networking.packet;

import dev.javamoding.fishingmastersmod.client.ClientFishingState;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;
public class StartMinigamePacket {
    public StartMinigamePacket() {}
    public StartMinigamePacket(FriendlyByteBuf buf) {}
    public void toBytes(FriendlyByteBuf buf) {
    }
    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            ClientFishingState.resetMinigame();
            ClientFishingState.isMinigameActive = true;
        });
        return true;
    };

}
