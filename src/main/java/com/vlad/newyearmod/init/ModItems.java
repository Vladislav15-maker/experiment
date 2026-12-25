package com.vlad.newyearmod.init;

import com.vlad.newyearmod.NewYearMod;
import com.vlad.newyearmod.items.*;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemFood;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.ArrayList;
import java.util.List;

@Mod.EventBusSubscriber(modid = NewYearMod.MODID)
public class ModItems {
    public static final List<Item> ITEMS = new ArrayList<>();

    public static final ItemArmor.ArmorMaterial FESTIVE_ARMOR = EnumHelper.addArmorMaterial(
        "FESTIVE", NewYearMod.MODID + ":festive", 15, new int[]{2, 4, 5, 2}, 15,
        SoundEvents.ITEM_ARMOR_EQUIP_LEATHER, 0.0F
    );

    public static Item SPARKLER;
    public static Item FROST_STAFF;
    public static Item SNOW_CANNON;
    public static Item TANGERINE;
    public static Item FESTIVE_COOKIE;
    public static Item OLIVIER_BOWL;
    public static Item ROAST_CHICKEN;
    public static Item CHAMPAGNE_BOTTLE;
    public static Item COLA_BOTTLE;
    public static Item SPRITE_BOTTLE;
    public static Item FANTA_BOTTLE;
    public static Item SPOON;
    public static Item SKATES_BOOTS;
    public static Item SANTA_HAT;
    public static Item REINDEER_EARS;
    public static Item TWISTED_HAT;
    public static Item FESTIVE_SWEATER;
    public static Item FESTIVE_PANTS;

    public static void init() {
        SPARKLER = register(new ItemSparkler());
        FROST_STAFF = register(new ItemFrostStaff());
        SNOW_CANNON = register(new ItemSnowCannon());
        TANGERINE = register(food("tangerine", 4, 0.5F));
        FESTIVE_COOKIE = register(food("festive_cookie", 3, 0.4F));
        OLIVIER_BOWL = register(food("olivier_bowl", 8, 0.8F));
        ROAST_CHICKEN = register(food("roast_chicken", 10, 0.9F));
        CHAMPAGNE_BOTTLE = register(new ItemDrinkBottle("champagne_bottle", 4, true));
        COLA_BOTTLE = register(new ItemDrinkBottle("cola_bottle", 4, false));
        SPRITE_BOTTLE = register(new ItemDrinkBottle("sprite_bottle", 4, false));
        FANTA_BOTTLE = register(new ItemDrinkBottle("fanta_bottle", 4, false));
        SPOON = register(new ItemSimpleTooltip("spoon", "§eЛожка для плавного поедания салатов и угощений за столом."));
        SKATES_BOOTS = register(armor("skates_boots", EntityEquipmentSlot.FEET));
        SANTA_HAT = register(armor("santa_hat", EntityEquipmentSlot.HEAD));
        REINDEER_EARS = register(armor("reindeer_ears", EntityEquipmentSlot.HEAD));
        TWISTED_HAT = register(armor("twisted_hat", EntityEquipmentSlot.HEAD));
        FESTIVE_SWEATER = register(armor("festive_sweater", EntityEquipmentSlot.CHEST));
        FESTIVE_PANTS = register(armor("festive_pants", EntityEquipmentSlot.LEGS));
    }

    private static Item register(Item item) {
        ITEMS.add(item);
        return item;
    }

    private static Item food(String name, int heal, float sat) {
        return new ItemFood(heal, sat, false)
            .setRegistryName(name)
            .setTranslationKey(NewYearMod.MODID + "." + name)
            .setCreativeTab(NewYearMod.NEWYEAR_TAB);
    }

    private static Item armor(String name, EntityEquipmentSlot slot) {
        return new ItemArmor(FESTIVE_ARMOR, 0, slot)
            .setRegistryName(name)
            .setTranslationKey(NewYearMod.MODID + "." + name)
            .setCreativeTab(NewYearMod.NEWYEAR_TAB);
    }

    @SubscribeEvent
    public static void onRegisterItems(RegistryEvent.Register<Item> event) {
        for (Item item : ITEMS) {
            event.getRegistry().register(item);
        }
    }

    @SubscribeEvent
    public static void onRegisterModels(ModelRegistryEvent event) {
        for (Item item : ITEMS) {
            ModelLoader.setCustomModelResourceLocation(
                item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory")
            );
        }
    }
}
