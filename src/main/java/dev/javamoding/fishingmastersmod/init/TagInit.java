package dev.javamoding.fishingmastersmod.init;

import dev.javamoding.fishingmastersmod.FishingMastersMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

import static net.minecraft.tags.TagEntry.tag;

public class TagInit {
    public static final TagKey<Block> NEEDS_EXAMPLE_TOOL = tag("needs_gold_tool");

    private static TagKey<Block> tag(String name) {
        return BlockTags.create(new ResourceLocation(FishingMastersMod.MODID,name));
    }
}
