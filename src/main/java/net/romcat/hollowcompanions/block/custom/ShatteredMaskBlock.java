package net.romcat.hollowcompanions.block.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.romcat.hollowcompanions.HollowCompanions;
import net.romcat.hollowcompanions.item.ModItems;

public class ShatteredMaskBlock extends Block {
    public enum MaskState implements StringIdentifiable {
        SHATTERED_1("shattered_1"),
        SHATTERED_2("shattered_2"),
        SHATTERED_3("shattered_3"),
        REPAIRED("repaired")
        ;

        public final String name;

        MaskState(String name) {
            this.name = name;
        }

        @Override
        public String asString() {
            return name;
        }
    }

    public static final EnumProperty<MaskState>  STATE = EnumProperty.of("state" , MaskState.class);

    public ShatteredMaskBlock(Settings settings) {
        super(settings);
        setDefaultState(this.getDefaultState().with(STATE , MaskState.SHATTERED_3));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(STATE);
    }

//    @Override
//    protected boolean isTransparent(BlockState state) {
//        return true;
//    }

//    @Override
//    protected boolean hasSidedTransparency(BlockState state) {
//        return true;
//    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {

        if(world.isClient()){
            return ActionResult.SUCCESS;
        }
        ServerWorld server = (ServerWorld) world;
        MaskState CurrentState = state.get(STATE);

        ItemStack itemStack = player.getMainHandStack();

        if(!itemStack.isOf(Items.BONE) && !itemStack.isOf(ModItems.voidBottle)){
            return ActionResult.PASS;
        }

        if(itemStack.isOf(ModItems.voidBottle) && CurrentState == MaskState.REPAIRED){
            server.removeBlock(pos , false);
            CowEntity cow = EntityType.COW.create(server);
            if(cow != null){
                cow.refreshPositionAndAngles(
                        pos.getX() + 0.5,
                        pos.getY(),
                        pos.getZ() + 0.5,
                        0,
                        0
                );
                world.spawnEntity(cow);
                if (!player.isCreative()) {
                    player.setStackInHand(player.getActiveHand(), new ItemStack(Items.GLASS_BOTTLE));
                }
            }
        }

        if(!itemStack.isOf(Items.BONE)){
            return ActionResult.SUCCESS;
        }

        BlockState newState = state;

        switch(CurrentState){
            case SHATTERED_3 -> {
                world.setBlockState(pos , state.with(STATE , MaskState.SHATTERED_2));
                newState = state.with(STATE , MaskState.SHATTERED_2);
            }
            case SHATTERED_2 -> {
                world.setBlockState(pos , state.with(STATE , MaskState.SHATTERED_1));
                newState = state.with(STATE , MaskState.SHATTERED_1);
            }
            case SHATTERED_1 -> {
                world.setBlockState(pos , state.with(STATE , MaskState.REPAIRED));
                newState = state.with(STATE , MaskState.REPAIRED);
            }

            case REPAIRED -> {
                return ActionResult.FAIL;
            }
        }
        if(newState != state){
            ((ServerWorld)world).spawnParticles(
                    ParticleTypes.HAPPY_VILLAGER,
                    pos.getX() + 0.5,
                    pos.getY() + 0.5,
                    pos.getZ() + 0.5,
                    8,
                    0.3,
                    0.1,
                    0.3,
                    0.0
            );
        }
        if(!player.isCreative()){
            itemStack.decrement(1);
        }
        return ActionResult.SUCCESS;


    }
}
