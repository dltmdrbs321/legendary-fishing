package dev.javamoding.fishingmastersmod.networking.packet;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import net.minecraft.world.item.ItemStack;
import dev.javamoding.fishingmastersmod.init.ItemInit; // 실제 ItemInit 경로
import java.util.function.Supplier;

public class EndMinigamePacket {
    private final boolean success;

    public EndMinigamePacket(boolean success) {
        this.success = success;
    }

    public EndMinigamePacket(FriendlyByteBuf buf) {
        this.success = buf.readBoolean();
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeBoolean(success);
    }

    public static void handle(EndMinigamePacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (msg.success) {
                var player = ctx.get().getSender(); // ServerPlayer
                if (player != null) {
                    player.getInventory().add(
                            new ItemStack(ItemInit.FisherToken.get(), 1)
                    );
                }
            }
        });
        ctx.get().setPacketHandled(true);
    }
}