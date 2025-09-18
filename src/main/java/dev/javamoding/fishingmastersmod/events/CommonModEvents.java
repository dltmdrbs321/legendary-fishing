package dev.javamoding.fishingmastersmod.events;


import dev.javamoding.fishingmastersmod.FishingMastersMod;
import dev.javamoding.fishingmastersmod.entity.SeaShell;
import dev.javamoding.fishingmastersmod.init.EntityInit;
import dev.javamoding.fishingmastersmod.client.ClientFishingState;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.event.entity.player.ItemFishedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;


@Mod.EventBusSubscriber(modid = FishingMastersMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CommonModEvents {
    @SubscribeEvent
    public static void entityAttributes(EntityAttributeCreationEvent event) {
        event.put(EntityInit.SEASHELL.get(), SeaShell.createseashellAttributes().build());

    }

    @SubscribeEvent
    public static void registerSpawnPlacements(SpawnPlacementRegisterEvent event) {
        event.register(EntityInit.SEASHELL.get(),
                SpawnPlacements.Type.IN_WATER,
                Heightmap.Types.OCEAN_FLOOR,
                SeaShell::canSpawn,
                SpawnPlacementRegisterEvent.Operation.OR
        );
    }

}
