package net.romcat.hollowcompanions.item;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.romcat.hollowcompanions.HollowCompanions;

public class ModItems {

    public static final Item voidBottle = registerItem("voidbottle" , new Item(new Item.Settings()));

    public static Item registerItem(String name , Item item){
        return Registry.register(Registries.ITEM , Identifier.of(HollowCompanions.MOD_ID , name) , item);
    }

    public static void registerModItems(){
        HollowCompanions.LOGGER.info("registering mod items for" + HollowCompanions.MOD_ID);
    }
}
