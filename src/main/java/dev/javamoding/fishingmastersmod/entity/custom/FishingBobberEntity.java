package dev.javamoding.fishingmastersmod.entity.custom;

import dev.javamoding.fishingmastersmod.FishingMastersMod;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook; // 변경점 1
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;

import java.util.List;


import dev.javamoding.fishingmastersmod.FishingMastersMod;

public class FishingBobberEntity extends FishingHook{

    public static final ResourceLocation CUSTOM_FISHING_LOOT =new ResourceLocation(FishingMastersMod.MODID,"data/loot_tables/entities/custom_fishing");

    public FishingBobberEntity(Player player, Level world) {
        super(player, world, 0,0);
    }

    public FishingBobberEntity(EntityType<? extends FishingHook> entityType, Level world) {
        super(entityType,world);
    }


}
