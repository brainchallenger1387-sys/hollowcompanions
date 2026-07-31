package net.romcat.hollowcompanions.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.romcat.hollowcompanions.HollowCompanions;
import net.romcat.hollowcompanions.block.ModBlocks;
import net.romcat.hollowcompanions.block.custom.ShatteredMaskBlock;
import net.romcat.hollowcompanions.component.ModDataComponents;

public class ModItemGroups {

    public static final ItemGroup MODITEMGROUP = Registry.register(Registries.ITEM_GROUP , Identifier.of(HollowCompanions.MOD_ID , "moditemgroup1") ,
            FabricItemGroup.builder()
                    .icon(()->{
                        ItemStack stack = new ItemStack(ModBlocks.shatteredmaskblock);
                        stack.set(ModDataComponents.MASK_STATE , ShatteredMaskBlock.MaskState.REPAIRED);
                        return stack;
                    })
                    .displayName(Text.translatable("itemGroup.hollowcompanions.moditemgroup1"))
                    .entries((displayContext, entries) -> {
                        ItemStack mask1 = new ItemStack(ModBlocks.shatteredmaskblock);
                        mask1.setCount(1);
                        ItemStack mask2 = mask1.copy();
                        ItemStack mask3 = mask1.copy();
                        ItemStack mask4 = mask1.copy();
                        mask1.set(ModDataComponents.MASK_STATE , ShatteredMaskBlock.MaskState.SHATTERED_3);
                        mask2.set(ModDataComponents.MASK_STATE , ShatteredMaskBlock.MaskState.SHATTERED_2);
                        mask3.set(ModDataComponents.MASK_STATE , ShatteredMaskBlock.MaskState.SHATTERED_1);
                        mask4.set(ModDataComponents.MASK_STATE , ShatteredMaskBlock.MaskState.REPAIRED);
                        entries.add(mask4);entries.add(mask1);entries.add(mask2);entries.add(mask3);
                        entries.add(ModItems.voidBottle);
                        entries.add(ModItems.knightSpawnEgg);
                        entries.add(ModItems.wanderingHuskSpawnEgg);
                    })
                    .build());


    public static void registerModItemGroups(){
        HollowCompanions.LOGGER.info("Registering ItemGroups for" + HollowCompanions.MOD_ID);
    }
}
