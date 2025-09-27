package dev.javamoding.fishingmastersmod.networking.packet;

<<<<<<< HEAD
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import net.minecraft.world.item.ItemStack;
import dev.javamoding.fishingmastersmod.init.ItemInit; // 실제 ItemInit 경로
import java.util.function.Supplier;

public class EndMinigamePacket {
    private final boolean success;

=======
import dev.javamoding.fishingmastersmod.client.ClientFishingState;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class EndMinigamePacket {
    // 필드: 미니게임 결과 (예: 성공/실패 여부)
    private final boolean success;

    // 생성자 (데이터 전송을 위해 서버에서 사용)
>>>>>>> a443917e72cbac69ea8ffa295b33e396e25e00e4
    public EndMinigamePacket(boolean success) {
        this.success = success;
    }

<<<<<<< HEAD
=======
    // 생성자 (FriendlyByteBuf로부터 데이터를 읽기 위해 클라이언트에서 사용)
>>>>>>> a443917e72cbac69ea8ffa295b33e396e25e00e4
    public EndMinigamePacket(FriendlyByteBuf buf) {
        this.success = buf.readBoolean();
    }

<<<<<<< HEAD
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
=======
    // 데이터를 FriendlyByteBuf에 쓰는 메서드
    public void toBytes(FriendlyByteBuf buf) {
        buf.writeBoolean(this.success);
    }

    // 패킷 처리 핸들러 (클라이언트 측에서 실행)
    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        // 클라이언트 스레드에서 작업을 수행하도록 큐에 넣습니다.
        context.enqueueWork(() -> {
            // 1. 클라이언트의 미니게임 상태를 종료합니다.
            ClientFishingState.isMinigameActive = false;
            // 미니게임 종료에 따른 추가적인 클라이언트 로직 (예: UI 숨기기 등)
            // ClientFishingState.finishMinigame(this.success);

            // 2. 미니게임 결과를 클라이언트에게 알립니다.
            if (this.success) {
                Minecraft.getInstance().player.sendSystemMessage(
                        net.minecraft.network.chat.Component.literal("낚시 미니게임 성공! 보상을 기대하세요.")
                );
            } else {
                Minecraft.getInstance().player.sendSystemMessage(
                        net.minecraft.network.chat.Component.literal("낚시 미니게임 실패. 다음 기회에!")
                );
            }
        });
        // 패킷 처리가 성공적으로 완료되었음을 알립니다.
        return true;
>>>>>>> a443917e72cbac69ea8ffa295b33e396e25e00e4
    }
}