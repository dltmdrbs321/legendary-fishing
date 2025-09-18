package dev.javamoding.fishingmastersmod.init;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;

import javax.swing.text.html.HTML;

public class TierInit {
    public static final ForgeTier EXAMPLE = new ForgeTier(
            2,
            300,
            (float).5,
            1,
            20,
            TagInit.NEEDS_EXAMPLE_TOOL,
            () -> Ingredient.of(Items.STRING)
    );

}
