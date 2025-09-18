package dev.javamoding.fishingmastersmod;


import dev.javamoding.fishingmastersmod.init.BlockInit;
import dev.javamoding.fishingmastersmod.init.CreativeTabInit;
import dev.javamoding.fishingmastersmod.init.EntityInit;
import dev.javamoding.fishingmastersmod.init.ItemInit;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(FishingMastersMod.MODID)
public class FishingMastersMod {
    public static final String MODID = "fishingmastersmod";

    public FishingMastersMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        BlockInit.BLOCKS.register(bus);
        ItemInit.ITEMS.register(bus);
        CreativeTabInit.TABS.register(bus);
        EntityInit.ENTITIES.register(bus);

    }
}
