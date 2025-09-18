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

    public static final RegistryObject<BlockItem> OLD_CHAIR_ITEM = addToTab(ITEMS.register("old_chair",
            () -> new BlockItem(BlockInit.OLD_CHAIR.get(),
                    new Item.Properties()
                            .rarity(Rarity.COMMON)
            )));

    public static final RegistryObject<FishingRodItem> OLD_FISHING_ROD = addToTab(ITEMS.register("old_fishing_rod",
            () -> new FishingRodItem(
                    new Item.Properties())
            ));

    public static final RegistryObject<ArmorItem> FISHER_HAT = addToTab(ITEMS.register("fisher_hat",
            () -> new ArmorItem(
                    ArmorMaterialInit.EXAMPLE,
                    ArmorItem.Type.HELMET,
                    new Item.Properties()

            )));
    public static final RegistryObject<BlockItem> WATER_ELEMENTAL_BLOCK = addToTab(ITEMS.register("water_elemental_block",
            () -> new BlockItem(BlockInit.WATER_ELEMENTAL_BLOCK.get(),
                    new Item.Properties()
                            .rarity(Rarity.RARE)
            )));
    public static final RegistryObject<BlockItem> DEEPSLATE_WATER_ELEMENTAL_BLOCK = addToTab(ITEMS.register("deepslate_water_elemental_block",
            () -> new BlockItem(BlockInit.DEEPSLATE_WATER_ELEMENTAL_BLOCK.get(),
                    new Item.Properties()
                            .rarity(Rarity.RARE)
            )));
    public static final RegistryObject<BlockItem> NETHER_WATER_ELEMENTAL_BLOCK = addToTab(ITEMS.register("nether_water_elemental_block",
            () -> new BlockItem(BlockInit.NETHER_WATER_ELEMENTAL_BLOCK.get(),
                    new Item.Properties()
                            .rarity(Rarity.RARE)
            )));
    public static final RegistryObject<BlockItem> END_WATER_ELEMENTAL_BLOCK = addToTab(ITEMS.register("end_water_elemental_block",
            () -> new BlockItem(BlockInit.END_WATER_ELEMENTAL_BLOCK.get(),
                    new Item.Properties()
                            .rarity(Rarity.RARE)
            )));


    public static final RegistryObject<Item> WATER_ELEMENTAL_SHARD = addToTab(ITEMS.register("water_elemental_shard",
            () -> new Item(new Item.Properties()
                    .stacksTo(64)
                    .rarity(Rarity.RARE)

            )));

    public static final RegistryObject<FishingRodItem> BEGINNER_ROD = addToTab(ITEMS.register("beginner_rod",
            () -> new FishingRodItem(new Item.Properties()
                    .rarity(Rarity.COMMON)
                    .stacksTo(1)
                    .setNoRepair()

            )));
}
