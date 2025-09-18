package dev.javamoding.fishingmastersmod.init;

import dev.javamoding.fishingmastersmod.init.tiers.ModArmorMaterial;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

public class ArmorMaterialInit {
    public static final ModArmorMaterial EXAMPLE = new ModArmorMaterial(
            new int[] { 500, 1200, 600, 400 },
            new int[] {11, 16, 15, 13},
            20,
            SoundEvents.ARMOR_EQUIP_IRON,
            () -> Ingredient.of(Items.LEATHER),
            "fisher_hat",
            0.1f,
            0.5f


    );
}
