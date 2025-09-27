package dev.javamoding.fishingmastersmod;

<<<<<<< HEAD
=======

>>>>>>> a443917e72cbac69ea8ffa295b33e396e25e00e4
import dev.javamoding.fishingmastersmod.init.BlockInit;
import dev.javamoding.fishingmastersmod.init.CreativeTabInit;
import dev.javamoding.fishingmastersmod.init.EntityInit;
import dev.javamoding.fishingmastersmod.init.ItemInit;
<<<<<<< HEAD
import dev.javamoding.fishingmastersmod.networking.ModNetworking; // ✅ 추가
import net.minecraftforge.common.MinecraftForge; // ✅ 추가
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent; // ✅ 추가
=======
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
>>>>>>> a443917e72cbac69ea8ffa295b33e396e25e00e4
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

<<<<<<< HEAD
        // ✅ setup 이벤트 리스너 등록
        bus.addListener(this::commonSetup);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        // ✅ 네트워크 채널 등록 (안전하게 enqueueWork로 실행)
        event.enqueueWork(ModNetworking::register);
    }
}
=======
    }
}
>>>>>>> a443917e72cbac69ea8ffa295b33e396e25e00e4
