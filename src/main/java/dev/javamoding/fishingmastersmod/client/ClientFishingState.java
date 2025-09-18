package dev.javamoding.fishingmastersmod.client;

import java.util.Random;

public class ClientFishingState {
    public static boolean isMinigameActive = false;
    public static int fishPosition = 50;
    public static int playerBarposition = 50;
    public static int gameTimer = 0;
    /** 플레이어가 조종하는 막대의 Y좌표 */
    public static int playerBarPosition = 50;


    /** 미니게임 성공 영역의 Y좌표 */
    public static int successZonePosition = 60;

    /** 미니게임 성공 게이지 (0 ~ 100) */
    public static int successGauge = 0;


    /**
     * 미니게임이 시작될 때 모든 값을 초기화하는 메소드
     */
    public static void resetMinigame() {
        isMinigameActive = true;
        playerBarPosition = 50;
        successGauge = 0;
        // 물고기 위치를 랜덤하게 설정 (예: 0~100 사이)
        fishPosition = new Random().nextInt(100);
    }
}
