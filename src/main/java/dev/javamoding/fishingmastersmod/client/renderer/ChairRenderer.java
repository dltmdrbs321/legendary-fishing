package dev.javamoding.fishingmastersmod.client.renderer; // 패키지 경로 확인

import dev.javamoding.fishingmastersmod.entity.custom.ChairEntity;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.MultiBufferSource; // 임포트 추가
import com.mojang.blaze3d.vertex.PoseStack; // 임포트 추가

public class ChairRenderer extends EntityRenderer<ChairEntity> {

    public ChairRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    // 이 메소드를 오버라이드해서 내용을 비워두는 것이 핵심입니다.
    @Override
    public void render(ChairEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        // 아무것도 그리지 않음
    }

    // null 대신 안전한 투명 텍스처 경로를 반환합니다.
    @Override
    public ResourceLocation getTextureLocation(ChairEntity pEntity) {
        return new ResourceLocation("minecraft", "textures/block/barrier.png");
    }
}