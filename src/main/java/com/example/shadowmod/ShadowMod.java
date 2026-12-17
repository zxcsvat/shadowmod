package com.example.shadowmod;

import com.example.shadowmod.init.ModEntities;
import com.example.shadowmod.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = ShadowMod.MODID, name = ShadowMod.NAME, version = ShadowMod.VERSION)
public class ShadowMod {
    public static final String MODID = "shadowmod";
    public static final String NAME = "Shadow Mod";
    public static final String VERSION = "1.0";

    @Mod.Instance
    public static ShadowMod instance;

    @SidedProxy(
        clientSide = "com.example.shadowmod.proxy.ClientProxy",
        serverSide = "com.example.shadowmod.proxy.CommonProxy"
    )
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        ModEntities.registerEntities();
        proxy.registerRenders();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
    }
}
