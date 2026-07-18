package net.romcat.hollowcompanions.block.custom;

import com.mojang.serialization.Codec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.context.LootContextParameterSet;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.BuiltinRegistries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.World;
import net.romcat.hollowcompanions.HollowCompanions;
import net.romcat.hollowcompanions.component.ModDataComponents;
import net.romcat.hollowcompanions.item.ModItems;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Random;

public class ShatteredMaskBlock extends Block {
    public  enum MaskState implements StringIdentifiable {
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

        public static MaskState fromString(String name){
            for(MaskState state : MaskState.values()){
                if(state.name.equals(name)){
                    return state;
                }
            }
            throw new IllegalArgumentException("Nonexistent Maskstate" + name);
        }
        public static final Codec<MaskState> CODEC =
                Codec.STRING.xmap(MaskState::fromString , MaskState::asString);
    }

    public static final EnumProperty<MaskState>  STATE = EnumProperty.of("state" , MaskState.class);

    public static final DirectionProperty FACING = HorizontalFacingBlock.FACING;

    public ShatteredMaskBlock(Settings settings) {
        super(settings);
        setDefaultState(this.getDefaultState().with(STATE , MaskState.SHATTERED_3).with(FACING , Direction.NORTH));
    }
    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(STATE , FACING);
    }

    @Override
    protected List<ItemStack> getDroppedStacks(BlockState state, LootContextParameterSet.Builder builder) {
        ItemStack tool = builder.get(LootContextParameters.TOOL);
        boolean HasSilktouch = false;
        if(tool != null){
            HasSilktouch = EnchantmentHelper.getLevel(builder.getWorld()
                    .getRegistryManager()
                    .getWrapperOrThrow(RegistryKeys.ENCHANTMENT)
                    .getOrThrow(Enchantments.SILK_TOUCH) , tool) > 0;
        }
        if(HasSilktouch){
            ItemStack drop = new ItemStack(this.asItem());
            drop.set(ModDataComponents.MASK_STATE , state.get(STATE));
            return List.of(drop);
        }
//        return List.of(new ItemStack(this.asItem()));
        return null;
    }


    //    @Override
//    protected void onStacksDropped(BlockState state, ServerWorld world, BlockPos pos, ItemStack tool, boolean dropExperience) {
//        super.onStacksDropped(state, world, pos, tool, dropExperience);
//    }

    //    @Override
//    protected boolean isTransparent(BlockState state) {
//        return true;
//    }

//    @Override
//    protected boolean hasSidedTransparency(BlockState state) {
//        return true;
//    }


    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
//        return getDefaultState().with(STATE , MaskState.SHATTERED_3).with(FACING , ctx.getHorizontalPlayerFacing().getOpposite());?
        ItemStack stack = ctx.getStack();
        return getDefaultState().with(STATE , stack.getOrDefault(ModDataComponents.MASK_STATE , MaskState.SHATTERED_3)).with(FACING , ctx.getHorizontalPlayerFacing().getOpposite());
    }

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
        Random random = new Random();

        switch(CurrentState){
            case SHATTERED_3 -> {
                int num = random.nextInt(1 , 20);
                if(num % 4 != 0) break;
                world.setBlockState(pos , state.with(STATE , MaskState.SHATTERED_2));
                newState = state.with(STATE , MaskState.SHATTERED_2);
            }
            case SHATTERED_2 -> {
                int num = random.nextInt(1 , 15);
                if(num % 3 != 0) break;
                world.setBlockState(pos , state.with(STATE , MaskState.SHATTERED_1));
                newState = state.with(STATE , MaskState.SHATTERED_1);
            }
            case SHATTERED_1 -> {
                int num = random.nextInt(1 , 10);
                if(num % 2 != 0) break;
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
                    5,
                    0.3,
                    0.1,
                    0.3,
                    1.0
            );
            ((ServerWorld)world).playSound(
                    null,
                    pos,
                    SoundEvents.BLOCK_DECORATED_POT_BREAK,
                    SoundCategory.BLOCKS,
                    1f,
                    1f
            );
        }
        else if(state != state.with(STATE, MaskState.REPAIRED)){
            ((ServerWorld)world).spawnParticles(
                    ParticleTypes.SMOKE,
                    pos.getX() + 0.5,
                    pos.getY() + 0.5,
                    pos.getZ() + 0.5,
                    5,
                    0.2,
                    0.1,
                    0.2,
                    0.0
            );
            ((ServerWorld)world).playSound(
                    null,
                    pos,
                    SoundEvents.BLOCK_DECORATED_POT_BREAK,
                    SoundCategory.BLOCKS,
                    1f,
                    1f
            );
        }
        if(!player.isCreative()){
            itemStack.decrement(1);
        }
        return ActionResult.SUCCESS;


    }
}
