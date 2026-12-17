package com.example.shadowmod.entity;

import com.example.shadowmod.ShadowMod;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.util.ResourceLocation;

public class RenderShadowKnight extends RenderBiped<EntityShadowKnight> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(ShadowMod.MODID, "textures/entity/shadow_knight.png");

    public RenderShadowKnight(RenderManager renderManagerIn) {
        super(renderManagerIn, new ModelBiped(), 0.5F);
        this.addLayer(new LayerBipedArmor(this));
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityShadowKnight entity) {
        return TEXTURE;
    }
}
