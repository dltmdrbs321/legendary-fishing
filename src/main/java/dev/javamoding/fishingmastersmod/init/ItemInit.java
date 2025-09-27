package dev.javamoding.fishingmastersmod.init;

import dev.javamoding.fishingmastersmod.FishingMastersMod;
import dev.javamoding.fishingmastersmod.init.tiers.ModArmorMaterial;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import static dev.javamoding.fishingmastersmod.init.CreativeTabInit.addToTab;
import dev.javamoding.fishingmastersmod.init.tiers.ModArmorMaterial;
import dev.javamoding.fishingmastersmod.init.ArmorMaterialInit;

public class ItemInit {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, FishingMastersMod.MODID);


    public static final RegistryObject<Item> FisherToken = addToTab(ITEMS.register("fisher_token",
            () -> new Item(new Item.Properties()
                    .stacksTo(16)
                    .rarity(Rarity.EPIC)

            )));

}
