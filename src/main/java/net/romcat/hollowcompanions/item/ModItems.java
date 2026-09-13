package net.romcat.hollowcompanions.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.potion.Potions;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.romcat.hollowcompanions.HollowCompanions;
import net.romcat.hollowcompanions.component.ModDataComponents;
import net.romcat.hollowcompanions.entity.ModEntities;
import net.romcat.hollowcompanions.entity.custom.TheKnightEntity;
import net.romcat.hollowcompanions.item.custom.CustomSpawnEggs;
import net.romcat.hollowcompanions.item.custom.KnightSpawnEgg;
import net.romcat.hollowcompanions.item.custom.UniversalTamer;

public class ModItems {

    public static final Item voidBottle = registerItem("voidbottle" , new Item(new Item.Settings()));

    public static final CustomSpawnEggs knightSpawnEgg =  (CustomSpawnEggs) registerItem("knightspawnegg" , new CustomSpawnEggs(new Item.Settings() , ModEntities.KNIGHT));

    public static final CustomSpawnEggs wanderingHuskSpawnEgg = (CustomSpawnEggs) registerItem("wanderinghuskspawnegg" ,
            new CustomSpawnEggs(new Item.Settings() ,  ModEntities.WANDERING_HUSK));
//    public static final CustomSpawnEggs KnightSpawnEgg
    public static final UniversalTamer universaltamer = (UniversalTamer) registerItem("universaltamer" , new UniversalTamer(new Item.Settings()));

    public static Item registerItem(String name , Item item){
        return Registry.register(Registries.ITEM , Identifier.of(HollowCompanions.MOD_ID , name) , item);
    }

    public static void registerModItems(){
        HollowCompanions.LOGGER.info("registering mod items for" + HollowCompanions.MOD_ID);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(entries -> {
            entries.add(ModItems.knightSpawnEgg);
            entries.add(ModItems.wanderingHuskSpawnEgg);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {
            ItemStack stack = PotionContentsComponent.createStack(Items.POTION , Potions.INFESTED);
//            entries.add(stack);
            entries.addAfter(stack , ModItems.voidBottle);
        });
    }
}
