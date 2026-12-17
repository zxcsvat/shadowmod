package com.example.shadowmod.init;

import com.example.shadowmod.ShadowMod;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemSword;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = ShadowMod.MODID)
public class ModItems {

    public static final Item.ToolMaterial SHADOW_TOOL_MATERIAL = EnumHelper.addToolMaterial(
            "SHADOW_TOOL", 4, 2500, 10.0F, 11.0F, 15
    );

    public static final ItemArmor.ArmorMaterial SHADOW_ARMOR_MATERIAL = EnumHelper.addArmorMaterial(
            "SHADOW_ARMOR", ShadowMod.MODID + ":shadow", 40, new int[]{4, 7, 9, 4}, 15, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND, 3.0F
    );

    public static final Item SHADOW_SWORD = new ItemSword(SHADOW_TOOL_MATERIAL)
            .setRegistryName(ShadowMod.MODID, "shadow_sword")
            .setUnlocalizedName(ShadowMod.MODID + ".shadow_sword")
            .setCreativeTab(CreativeTabs.COMBAT);

    public static final Item SHADOW_HELMET = new ItemArmor(SHADOW_ARMOR_MATERIAL, 1, EntityEquipmentSlot.HEAD)
            .setRegistryName(ShadowMod.MODID, "shadow_helmet")
            .setUnlocalizedName(ShadowMod.MODID + ".shadow_helmet")
            .setCreativeTab(CreativeTabs.COMBAT);

    public static final Item SHADOW_CHESTPLATE = new ItemArmor(SHADOW_ARMOR_MATERIAL, 1, EntityEquipmentSlot.CHEST)
            .setRegistryName(ShadowMod.MODID, "shadow_chestplate")
            .setUnlocalizedName(ShadowMod.MODID + ".shadow_chestplate")
            .setCreativeTab(CreativeTabs.COMBAT);

    public static final Item SHADOW_LEGGINGS = new ItemArmor(SHADOW_ARMOR_MATERIAL, 2, EntityEquipmentSlot.LEGS)
            .setRegistryName(ShadowMod.MODID, "shadow_leggings")
            .setUnlocalizedName(ShadowMod.MODID + ".shadow_leggings")
            .setCreativeTab(CreativeTabs.COMBAT);

    public static final Item SHADOW_BOOTS = new ItemArmor(SHADOW_ARMOR_MATERIAL, 1, EntityEquipmentSlot.FEET)
            .setRegistryName(ShadowMod.MODID, "shadow_boots")
            .setUnlocalizedName(ShadowMod.MODID + ".shadow_boots")
            .setCreativeTab(CreativeTabs.COMBAT);

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().registerAll(
                SHADOW_SWORD,
                SHADOW_HELMET,
                SHADOW_CHESTPLATE,
                SHADOW_LEGGINGS,
                SHADOW_BOOTS
        );
    }

    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        registerItemModel(SHADOW_SWORD);
        registerItemModel(SHADOW_HELMET);
        registerItemModel(SHADOW_CHESTPLATE);
        registerItemModel(SHADOW_LEGGINGS);
        registerItemModel(SHADOW_BOOTS);
    }

    private static void registerItemModel(Item item) {
        ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
    }
}
