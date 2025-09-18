package dev.javamoding.fishingmastersmod.init;

import dev.javamoding.fishingmastersmod.FishingMastersMod;
import dev.javamoding.fishingmastersmod.block.custom.OldChairBlock;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class BlockInit {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, FishingMastersMod.MODID);

    public static final RegistryObject<Block> OLD_CHAIR = BLOCKS.register("old_chair",
            () -> new OldChairBlock(BlockBehaviour.Properties.of() // new Block() -> new OldChairBlock()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(5.0f, 17f)
                    .noOcclusion()
            ));

    public static final RegistryObject<DropExperienceBlock> WATER_ELEMENTAL_BLOCK = BLOCKS.register("water_elemental_block",
            () -> new DropExperienceBlock(
                    BlockBehaviour.Properties.copy(Blocks.DIAMOND_ORE),
                    UniformInt.of(6,9)
                    ));

    public static final RegistryObject<DropExperienceBlock> DEEPSLATE_WATER_ELEMENTAL_BLOCK = BLOCKS.register("deepslate_water_elemental_block",
            () -> new DropExperienceBlock(
                    BlockBehaviour.Properties.copy(Blocks.DIAMOND_ORE),
                    UniformInt.of(6,9)
            ));

    public static final RegistryObject<DropExperienceBlock> NETHER_WATER_ELEMENTAL_BLOCK = BLOCKS.register("nether_water_elemental_block",
            () -> new DropExperienceBlock(
                    BlockBehaviour.Properties.copy(Blocks.DIAMOND_ORE),
                    UniformInt.of(6,9)
            ));

    public static final RegistryObject<DropExperienceBlock> END_WATER_ELEMENTAL_BLOCK = BLOCKS.register("end_water_elemental_block",
            () -> new DropExperienceBlock(
                    BlockBehaviour.Properties.copy(Blocks.DIAMOND_ORE),
                    UniformInt.of(6,9)
            ));
    public static final RegistryObject<Block> TEST_BLOCK = BLOCKS.register("test_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE)));
}
