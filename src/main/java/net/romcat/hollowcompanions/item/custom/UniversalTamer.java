package net.romcat.hollowcompanions.item.custom;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;

public class UniversalTamer extends Item {
    public UniversalTamer(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity entity, Hand hand) {
//        return super.useOnEntity(stack, user, entity, hand);
        if(entity instanceof TameableEntity && !((TameableEntity) entity).isTamed()){
            ((TameableEntity) entity).setOwner(user);
            return ActionResult.SUCCESS;
        }
        else{
            return ActionResult.PASS;
        }
    }
}
