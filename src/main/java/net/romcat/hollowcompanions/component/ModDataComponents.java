package net.romcat.hollowcompanions.component;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.component.ComponentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.romcat.hollowcompanions.HollowCompanions;
import net.romcat.hollowcompanions.block.custom.ShatteredMaskBlock;

public class ModDataComponents {

    public static <T> ComponentType<T> registerDataComponents(String name , Codec<T> codec){
        return Registry.register(Registries.DATA_COMPONENT_TYPE , Identifier.of(HollowCompanions.MOD_ID , name) ,
                ComponentType.<T>builder()
                        .codec(codec)
                        .build());
    }

    public static ComponentType<ShatteredMaskBlock.MaskState> MASK_STATE =registerDataComponents("maskstate" ,
            ShatteredMaskBlock.MaskState.CODEC);

//    public static final ComponentType<Integer> SOULS =
//            Registry.register(Registries.DATA_COMPONENT_TYPE , Identifier.of(HollowCompanions.MOD_ID , "souls") ,
//                    ComponentType.<Integer>builder()
//                            .codec(Codec.INT)
//                            .build());


    public static void registerModDataComponents(){
        HollowCompanions.LOGGER.info("registering Data components for" + HollowCompanions.MOD_ID);
    }
}
