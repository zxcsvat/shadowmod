package com.example.shadowmod.proxy;

import com.example.shadowmod.entity.EntityShadowKnight;
import com.example.shadowmod.entity.RenderShadowKnight;
import net.minecraftforge.fml.client.registry.RenderingRegistry;

public class ClientProxy extends CommonProxy {
    @Override
    public void registerRenders() {
        RenderingRegistry.registerEntityRenderingHandler(EntityShadowKnight.class, RenderShadowKnight::new);
    }
}
