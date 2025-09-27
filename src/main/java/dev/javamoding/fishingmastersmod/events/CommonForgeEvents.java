// dev/javamoding/fishingmastersmod/events/CommonForgeEvents.java
package dev.javamoding.fishingmastersmod.events;

import dev.javamoding.fishingmastersmod.FishingMastersMod;
import dev.javamoding.fishingmastersmod.client.ClientFishingState;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.entity.player.ItemFishedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

// *** 중요: bus = Mod.EventBusSubscriber.Bus.FORGE 로 설정 ***
@Mod.EventBusSubscriber(modid = FishingMastersMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CommonForgeEvents {

    @SubscribeEvent
    public static void fishedEvent(ItemFishedEvent event) {
        // 이 코드는 이제 올바른 위치에 있습니다.
        event.setCanceled(true);

        // 싱글플레이어 테스트를 위해 클라이언트 상태를 직접 변경합니다.
        ClientFishingState.resetMinigame();
    }
}