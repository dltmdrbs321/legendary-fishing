package dev.javamoding.fishingmastersmod.client;

public class ClientFishingGaugeData {
    private static int player_fishing_gauge;
    public static void set(int fishing_gauge){
        ClientFishingGaugeData.player_fishing_gauge = fishing_gauge;
    }

    private static int getPlayer_fishing_gauge() {
        return player_fishing_gauge;
    }
}
