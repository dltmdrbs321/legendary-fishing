// dev/javamoding/fishingmastersmod/events/ClientForgeEvents.java
package dev.javamoding.fishingmastersmod.events;

import dev.javamoding.fishingmastersmod.FishingMastersMod;
import dev.javamoding.fishingmastersmod.client.ClientFishingState;
<<<<<<< HEAD
import net.minecraft.client.Minecraft;
=======
import dev.javamoding.fishingmastersmod.init.ItemInit;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.ItemLike;
>>>>>>> a443917e72cbac69ea8ffa295b33e396e25e00e4
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
<<<<<<< HEAD
import dev.javamoding.fishingmastersmod.networking.ModNetworking;
import dev.javamoding.fishingmastersmod.networking.packet.EndMinigamePacket;
=======
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import dev.javamoding.fishingmastersmod.networking.packet.EndMinigamePacket;
import net.minecraftforge.registries.RegistryObject;
>>>>>>> a443917e72cbac69ea8ffa295b33e396e25e00e4

@Mod.EventBusSubscriber(modid = FishingMastersMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ClientForgeEvents {

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        // Tick이 끝나는 시점에 한번만 실행
        if (event.phase == TickEvent.Phase.END) {
            // 미니게임이 활성화 상태일 때만 아래 로직 실행
            if (ClientFishingState.isMinigameActive) {

                // --- 1. 플레이어 입력 처리 ---
                if (Minecraft.getInstance().options.keyUse.isDown()) {
                    // 우클릭(사용)을 누르면 막대가 위로 올라감
                    ClientFishingState.playerBarPosition -= 5;
                } else {
                    // 안 누르면 중력처럼 서서히 아래로 내려감
                    ClientFishingState.playerBarPosition += 3;
                }

                // --- 2. 막대가 화면 밖으로 나가지 않도록 위치 보정 ---
                // (게이지 높이가 150, 막대 높이가 30이라고 가정)
                if (ClientFishingState.playerBarPosition < 0) {
                    ClientFishingState.playerBarPosition = 0;
                }
                if (ClientFishingState.playerBarPosition > 120) { // 150 - 30
                    ClientFishingState.playerBarPosition = 120;
                }

                // --- 3. 물고기 움직임 처리 ---
                // (간단한 예시: 10% 확률로 위아래로 조금씩 움직임)
                if (Math.random() < 0.1) {
                    ClientFishingState.fishPosition += (Math.random() * 10 - 5); // -5 ~ +5 사이로 움직임
                }
                // 물고기도 화면 밖으로 나가지 않도록 보정
                if (ClientFishingState.fishPosition < 0) {
                    ClientFishingState.fishPosition = 0;
                }
                if (ClientFishingState.fishPosition > 134) { // 150 - 16
                    ClientFishingState.fishPosition = 134;
                }

                // --- 4. 성공/실패 판정 ---
                // 플레이어 막대가 물고기 위치에 겹쳐있는지 확인
                if (ClientFishingState.playerBarPosition <= ClientFishingState.fishPosition &&
                        ClientFishingState.playerBarPosition + 30 >= ClientFishingState.fishPosition + 16) {
                    // 겹쳐있으면 성공 게이지 증가
                    ClientFishingState.successGauge += 2;
                } else {
                    // 겹치지 않으면 성공 게이지 감소
                    ClientFishingState.successGauge -= 1;
                }
                // 게이지가 0 밑으로 내려가지 않도록 보정
                if (ClientFishingState.successGauge < 0) {
                    ClientFishingState.successGauge = 0;
                }

                // --- 5. 게임 종료 조건 확인 ---
                if (ClientFishingState.successGauge >= 100) {
                    // 성공! 미니게임을 종료합니다.
                    ClientFishingState.isMinigameActive = false;
<<<<<<< HEAD
                    System.out.println("낚시 성공!"); // 테스트용 메시지
                    ModNetworking.sendToServer(new EndMinigamePacket(true));
=======
                    ItemStack reward = new ItemStack(ItemInit.FisherToken.get(), 1);
                    System.out.println("낚시 성공!"); // 테스트용 메시지
                    // TODO: 나중에 여기에 서버로 "낚시 성공했으니 아이템 주세요" 라는 패킷을 보내는 로직 추가
>>>>>>> a443917e72cbac69ea8ffa295b33e396e25e00e4
                }

                // TODO: 여기에 타이머를 추가해서 시간이 다 되면 실패하도록 만들 수도 있습니다.
            }
        }
    }
}