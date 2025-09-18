package dev.javamoding.fishingmastersmod.init;

import dev.javamoding.fishingmastersmod.FishingMastersMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

@Mod.EventBusSubscriber(modid = FishingMastersMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CreativeTabInit {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FishingMastersMod.MODID);

    public static final List<Supplier<? extends ItemLike>> FISHINGMASTERS_TAB_ITEMS = new ArrayList<>();

    public static final RegistryObject<CreativeModeTab> FISHINGMASTERS_TAB = TABS.register("fishingmasters_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.fishingmasters_tab"))
                    .icon(ItemInit.FisherToken.get()::getDefaultInstance)
                    .displayItems((itemDisplayParameters, output) ->
                            FISHINGMASTERS_TAB_ITEMS.forEach(itemLike -> output.accept(itemLike.get())))
                    .build()
    );

    @SubscribeEvent
    public static void BuildContents(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS){
            event.accept(ItemInit.OLD_CHAIR_ITEM);
        }

        if(event.getTab() == FISHINGMASTERS_TAB.get()) {
            event.accept(Items.FISHING_ROD);
        }
    }
    public static <T extends Item> RegistryObject<T> addToTab(RegistryObject<T> itemLike) {
        FISHINGMASTERS_TAB_ITEMS.add(itemLike);
        return itemLike;
    }


}
