package net.romcat.hollowcompanions.item.custom;

import net.minecraft.block.Block;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Equipment;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import net.romcat.hollowcompanions.block.custom.ShatteredMaskBlock;
import net.romcat.hollowcompanions.component.ModDataComponents;

public class MaskBlockItem extends BlockItem implements Equipment {
    public MaskBlockItem(Block block, Settings settings) {
        super(block, settings);
    }

//    @Override
//    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
//        ItemStack stack = user.getStackInHand(hand);
//
//        if(user.getEquippedStack(EquipmentSlot.HEAD).isEmpty()){
//            if(world.isClient()){
//                return TypedActionResult.success(stack , true);
//            }
//            ItemStack copy = stack.copy();
//            copy.setCount(1);
//            user.equipStack(EquipmentSlot.HEAD , copy);
//            if(!user.isCreative()){
//                stack.decrement(1);
//            }
//        }
//        else{
//           return TypedActionResult.pass(stack);
//        }
//        return TypedActionResult.success(stack , world.isClient());
//    }


    @Override
    public Text getName(ItemStack stack) {
        ShatteredMaskBlock.MaskState state = stack.getOrDefault(ModDataComponents.MASK_STATE , ShatteredMaskBlock.MaskState.SHATTERED_3);
        return switch(state){
            case SHATTERED_3 -> Text.translatable("item.hollowcompanions.shatteredmask");
            case SHATTERED_2 -> Text.translatable("item.hollowcompanions.tornmask");
            case SHATTERED_1 -> Text.translatable("item.hollowcompanions.fracturedmask");
            case REPAIRED -> Text.translatable("item.hollowcompanions.repairedmask");
        };
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        // Delegate to vanilla helper, which does the same logic as above
        return this.equipAndSwap(this, world, user, hand);
    }

    @Override
    public EquipmentSlot getSlotType() {
        return EquipmentSlot.HEAD;
    }

    @Override
    public RegistryEntry<SoundEvent> getEquipSound() {
        return SoundEvents.ITEM_ARMOR_EQUIP_GENERIC;
    }
}
