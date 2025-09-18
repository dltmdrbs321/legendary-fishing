package dev.javamoding.fishingmastersmod.client;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.javamoding.fishingmastersmod.FishingMastersMod;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.gui.overlay.GuiOverlayManager;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;
import dev.javamoding.fishingmastersmod.client.ClientFishingState;

public class FishingHudOverlay {


    public static final ResourceLocation FILLED_FISHING_GAUGE = new ResourceLocation(FishingMastersMod.MODID,
            "textures/gauge/filled_fishing_gauge.png");

    public static final ResourceLocation EMPTY_FISHING_GAUGE = new ResourceLocation(FishingMastersMod.MODID,
            "textures/gauge/empty_fishing_gauge.png");

    public static final ResourceLocation PLAYER_BAR = new ResourceLocation(FishingMastersMod.MODID,
            "textures/gui/player_bar.png");
    public static final ResourceLocation FISH_ICON = new ResourceLocation(FishingMastersMod.MODID,
            "textures/gui/fish_icon.png");
    public static final ResourceLocation FISHING_BAR = new ResourceLocation(FishingMastersMod.MODID,
            "textures/gui/fishing_bar.png");


    public static final IGuiOverlay HUD_GAUGE = ((forgeGui, guiGraphics, partialTicks, screenWidth, screenHeight) -> {
        if (!ClientFishingState.isMinigameActive) {
            return;
        }
        int x = screenWidth / 3 - 20;
        int y = screenHeight / 3;
        int bary = y + 50;
        int barx = x + 10;
        int barWidth = 10;
        int barHeight = 100;
        int currentProgress = (int)(180 * ClientFishingState.successGauge / 100.0f);

        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0f,1.0f,1.0f,1.0f);
        RenderSystem.setShaderTexture(0, EMPTY_FISHING_GAUGE);
        guiGraphics.blit(EMPTY_FISHING_GAUGE, x, y, 0,0,180,10,180,10);
        RenderSystem.setShaderTexture(0,FILLED_FISHING_GAUGE);
        guiGraphics.blit(FILLED_FISHING_GAUGE, x, y, 0, 0, currentProgress, 10, 180, 10);
        int playerBarY = bary + ClientFishingState.playerBarPosition;
        int playerBarX = barx - (12 - barWidth) / 2;
        int fishY = bary + ClientFishingState.fishPosition;
        guiGraphics.blit(FISHING_BAR, x, bary, 0, 0, barWidth, barHeight, barWidth, barHeight);
        guiGraphics.blit(PLAYER_BAR, x, playerBarY, 0, 0, 12, 30, 12, 30);
        guiGraphics.blit(FISH_ICON, x, fishY, 0, 0, 20, 20, 20, 20);


    } );



}
