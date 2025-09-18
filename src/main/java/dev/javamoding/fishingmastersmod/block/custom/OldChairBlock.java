package dev.javamoding.fishingmastersmod.block.custom;

import dev.javamoding.fishingmastersmod.init.EntityInit;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand; // InteractionHand 임포트 추가
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;

import java.util.List;

public class OldChairBlock extends Block {

    public OldChairBlock(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        // 서버에서만 실행
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        // 해당 위치에 이미 의자 엔티티가 있는지 확인
        List<Entity> existingChairs = level.getEntitiesOfClass(Entity.class, new AABB(pos), (entity) -> entity.getType() == EntityInit.CHAIR.get());

        // 의자 엔티티가 없으면 새로 소환해서 플레이어를 태움
        if (existingChairs.isEmpty()) {
            Entity chairEntity = EntityInit.CHAIR.get().create(level);
            if (chairEntity != null) {
                chairEntity.setPos(pos.getX() + 0.5, pos.getY() + 0.4, pos.getZ() + 0.5);
                level.addFreshEntity(chairEntity);
                player.startRiding(chairEntity);
            }
        }

        return InteractionResult.SUCCESS;
    }
}