package net.romcat.hollowcompanions.sound;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.romcat.hollowcompanions.HollowCompanions;

public class ModSounds {

    public static final SoundEvent KnightHurtSound = registerSound("knighthurt");
    public static final SoundEvent KnightHurtDoubleSound = registerSound("knighthurtdouble");


    public static SoundEvent registerSound(String name){
        return Registry.register(Registries.SOUND_EVENT , Identifier.of(HollowCompanions.MOD_ID , name),
                SoundEvent.of(Identifier.of(HollowCompanions.MOD_ID , name)));
    }

    public static void registerModSounds(){
        HollowCompanions.LOGGER.info("registering Mod sounds for " + HollowCompanions.MOD_ID);
    }
}
