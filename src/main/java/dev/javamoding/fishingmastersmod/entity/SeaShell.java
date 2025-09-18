package dev.javamoding.fishingmastersmod.entity;

import dev.javamoding.fishingmastersmod.init.EntityInit;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.animal.Salmon;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.monster.Guardian;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

import javax.annotation.Nullable;
import java.awt.geom.Arc2D;

public class SeaShell extends WaterAnimal {

    public SeaShell(EntityType<? extends WaterAnimal> type, Level level) {
        super(type, level);
    }

    public SeaShell(Level level, double x, double y, double z) {
        this(EntityInit.SEASHELL.get(), level);
        setPos(x, y, z);

    }
    public  SeaShell(Level level, BlockPos position) {
        this(level, position.getX(), position.getY(), position.getZ());
    }

    @Nullable
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor p_28332_, DifficultyInstance p_28333_, MobSpawnType p_28334_, @Nullable SpawnGroupData p_28335_, @Nullable CompoundTag p_28336_) {
        this.setAirSupply(this.getMaxAirSupply());
        this.setXRot(0.0F);
        return super.finalizeSpawn(p_28332_, p_28333_, p_28334_, p_28335_, p_28336_);
    }

    @Override
    protected void registerGoals() {
        this. goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(9, new AvoidEntityGoal(this, Salmon.class, 8.0F, (double)1.0F, (double)1.0F));


    }

    public static AttributeSupplier.Builder createseashellAttributes() {
        return Mob.createMobAttributes().add(Attributes.MOVEMENT_SPEED , (double) 0.5f);
    }

    public static boolean canSpawn (EntityType<SeaShell> entityType, ServerLevelAccessor level, MobSpawnType spawnType, BlockPos position, RandomSource random){
        return WaterAnimal.checkMobSpawnRules(entityType, level, spawnType, position, random);
    }
}
