package net.romcat.hollowcompanions.item.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.FluidBlock;
import net.minecraft.block.entity.Spawner;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.romcat.hollowcompanions.entity.ModEntities;
import net.romcat.hollowcompanions.entity.custom.TheKnightEntity;

import java.util.Objects;

public class KnightSpawnEgg extends Item {
    public KnightSpawnEgg(Settings settings) {
        super(settings);
    }

//    @Override
//    public ActionResult useOnBlock(ItemUsageContext context) {
//        if(!context.getWorld().isClient()){
//            TheKnightEntity knight = ModEntities.KNIGHT.spawn(
//                    (ServerWorld) context.getWorld(),
//                    context.getBlockPos(),
//                    SpawnReason.SPAWN_EGG);
//            if(knight == null) return ActionResult.PASS;
//            else{
//                knight.refreshPositionAndAngles(
//                       context.getBlockPos().getX() + 0.5,
//                        context.getBlockPos().getY() + 0.5,
//                        context.getBlockPos().getZ() + 0.5
//                );
//                return ActionResult.SUCCESS;
//            }
//        }
//        else{
//            return ActionResult.PASS;
//        }
//    }
    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        if (!(world instanceof ServerWorld)) {
            return ActionResult.SUCCESS;
        }
        else {
            ItemStack itemStack = context.getStack();
            BlockPos blockPos = context.getBlockPos();
            Direction direction = context.getSide();
            BlockState blockState = world.getBlockState(blockPos);
            if (world.getBlockEntity(blockPos) instanceof Spawner spawner) {
                spawner.setEntityType(ModEntities.KNIGHT, world.getRandom());
                world.updateListeners(blockPos, blockState, blockState, Block.NOTIFY_ALL);
                world.emitGameEvent(context.getPlayer(), GameEvent.BLOCK_CHANGE, blockPos);
                itemStack.decrement(1);
                return ActionResult.CONSUME;
            }
            else {
                BlockPos blockPos2;
                if (blockState.getCollisionShape(world, blockPos).isEmpty()) {
                    blockPos2 = blockPos;
                } else {
                    blockPos2 = blockPos.offset(direction);
                }

                if (ModEntities.KNIGHT.spawnFromItemStack(
                        (ServerWorld)world,
                        itemStack,
                        context.getPlayer(),
                        blockPos2,
                        SpawnReason.SPAWN_EGG,
                        true,
                        !Objects.equals(blockPos, blockPos2) && direction == Direction.UP
                )
                        != null) {
                    itemStack.decrement(1);
                    world.emitGameEvent(context.getPlayer(), GameEvent.ENTITY_PLACE, blockPos);
                }

                return ActionResult.CONSUME;
            }
        }
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);
        BlockHitResult blockHitResult = raycast(world, user, RaycastContext.FluidHandling.SOURCE_ONLY);
        if (blockHitResult.getType() != HitResult.Type.BLOCK) {
            return TypedActionResult.pass(itemStack);
        }

        if (!(world instanceof ServerWorld)) {
            return TypedActionResult.success(itemStack);
        }

        BlockPos blockPos = blockHitResult.getBlockPos();
        if (!(world.getBlockState(blockPos).getBlock() instanceof FluidBlock)) {
            return TypedActionResult.pass(itemStack);
        }

        if (world.canPlayerModifyAt(user, blockPos) && user.canPlaceOn(blockPos, blockHitResult.getSide(), itemStack)) {
//            EntityType<?> entityType = this.getEntityType(itemStack);
            Entity entity = ModEntities.KNIGHT.spawnFromItemStack((ServerWorld)world, itemStack, user, blockPos, SpawnReason.SPAWN_EGG, false, false);
            if (entity == null) {
                return TypedActionResult.pass(itemStack);
            }

            itemStack.decrementUnlessCreative(1, user);
            user.incrementStat(Stats.USED.getOrCreateStat(this));
            world.emitGameEvent(user, GameEvent.ENTITY_PLACE, entity.getPos());
            return TypedActionResult.consume(itemStack);
        } else {
            return TypedActionResult.fail(itemStack);
        }
    }
}
