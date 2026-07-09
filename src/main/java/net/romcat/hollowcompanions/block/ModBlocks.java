package net.romcat.hollowcompanions.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.romcat.hollowcompanions.HollowCompanions;
import net.romcat.hollowcompanions.block.custom.ShatteredMaskBlock;

public class ModBlocks {
    private static Block registerBlock(String name , Block block){
        registerBlockItem(name , block);
        return Registry.register(Registries.BLOCK , Identifier.of(HollowCompanions.MOD_ID , name) , block);
    }

    private static void registerBlockItem(String name , Block block){
        Registry.register(Registries.ITEM , Identifier.of(HollowCompanions.MOD_ID , name) , new BlockItem(block ,
                new Item.Settings()));
    }

    public static Block shatteredmaskblock = registerBlock("maskblock" , new ShatteredMaskBlock(
            AbstractBlock.Settings.create().requiresTool().strength(2.0f).sounds(BlockSoundGroup.BONE).nonOpaque())
    );

    public static void registerModBlocks(){
        HollowCompanions.LOGGER.info("registers Mod blocks for " + HollowCompanions.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
            entries.add(ModBlocks.shatteredmaskblock);
        });

    }
}
