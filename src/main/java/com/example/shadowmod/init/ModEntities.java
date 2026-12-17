package com.example.shadowmod.init;

import com.example.shadowmod.ShadowMod;
import com.example.shadowmod.entity.EntityShadowKnight;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.init.Biomes;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.EntityRegistry;

public class ModEntities {
    public static void registerEntities() {
        EntityRegistry.registerModEntity(
                new ResourceLocation(ShadowMod.MODID, "shadow_knight"),
                EntityShadowKnight.class,
                "shadow_knight",
                1,
                ShadowMod.instance,
                64,
                3,
                true,
                0x1A1A1A,
                0x8A2BE2
        );

        EntityRegistry.addSpawn(
                EntityShadowKnight.class,
                15,
                1,
                2,
                EnumCreatureType.MONSTER,
                Biomes.PLAINS, Biomes.FOREST, Biomes.TAIGA, Biomes.SWAMPLAND
        );
    }
}
