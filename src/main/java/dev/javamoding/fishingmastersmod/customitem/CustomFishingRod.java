package dev.javamoding.fishingmastersmod.customitem;

import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.Level;
import net.minecraft.stats.Stats;

public class CustomFishingRod extends FishingRodItem{
    public CustomFishingRod(Properties properties){
        super(properties);
    }
    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);

        if(player.fishing != null) {
            if(!world.isClientSide) {
                int lootCaught = player.fishing.retrieve(itemStack);

            }

            world.playSound(null,player.getX(),player.getY(),player.getZ(),SoundEvents.FISHING_BOBBER_RETRIEVE,SoundSource.NEUTRAL,0.8F,0.7F);
            player.awardStat(Stats.ITEM_USED.get(this));
            return InteractionResultHolder.success(itemStack);
        }
        return null;
    }


}
