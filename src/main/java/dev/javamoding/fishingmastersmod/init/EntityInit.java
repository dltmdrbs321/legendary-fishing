package dev.javamoding.fishingmastersmod.init;

import dev.javamoding.fishingmastersmod.FishingMastersMod;
import dev.javamoding.fishingmastersmod.entity.SeaShell;
import dev.javamoding.fishingmastersmod.entity.custom.ChairEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class EntityInit {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, FishingMastersMod.MODID);

    public static final RegistryObject<EntityType<SeaShell>> SEASHELL = ENTITIES.register("seashell",
            () -> EntityType.Builder.<SeaShell>of(SeaShell:: new, MobCategory.WATER_CREATURE)
                    .sized(1.0f, 1.0f)
                    .build(new ResourceLocation(FishingMastersMod.MODID, "seashell").toString())
    );
    public static final RegistryObject<EntityType<ChairEntity>> CHAIR = ENTITIES.register("chair_entity",
            () -> EntityType.Builder.<ChairEntity>of(ChairEntity:: new, MobCategory.MISC)
                    .sized(0.5f, 0.5f)
                    .build(new ResourceLocation(FishingMastersMod.MODID, "chair_entity").toString())
    );


}
