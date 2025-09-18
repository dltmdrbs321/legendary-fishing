package dev.javamoding.fishingmastersmod.client.renderer;

import dev.javamoding.fishingmastersmod.FishingMastersMod;
import dev.javamoding.fishingmastersmod.client.model.SeaShellModel;
import dev.javamoding.fishingmastersmod.entity.SeaShell;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;



public class SeaShellRenderer extends MobRenderer<SeaShell, SeaShellModel<SeaShell>> {

    public static final  ResourceLocation TEXTURE =
            new ResourceLocation(FishingMastersMod.MODID, "textures/entity/seashell.png");

    public SeaShellRenderer(EntityRendererProvider.Context ctx) {
        super(ctx,new SeaShellModel<>(ctx.bakeLayer(SeaShellModel.LAYER_LOCATION)),1.0f);
    }

    @Override
    public ResourceLocation getTextureLocation(SeaShell entity) {
        return TEXTURE;
    }
}
