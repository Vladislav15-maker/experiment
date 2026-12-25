package com.vlad.newyearmod.init;

import com.vlad.newyearmod.NewYearMod;
import com.vlad.newyearmod.blocks.BlockFestiveGarland;
import com.vlad.newyearmod.blocks.BlockGiftBox;
import com.vlad.newyearmod.blocks.BlockTreeStar;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.ArrayList;
import java.util.List;

@Mod.EventBusSubscriber(modid = NewYearMod.MODID)
public class ModBlocks {
    public static final List<Block> BLOCKS = new ArrayList<>();

    public static Block GIFT_BOX;
    public static Block FESTIVE_GARLAND;
    public static Block TREE_STAR;
    public static Block FESTIVE_TABLE;
    public static Block FESTIVE_CHAIR;
    public static Block DRINK_GLASS_BLOCK;

    public static void init() {
        GIFT_BOX = register(new BlockGiftBox());
        FESTIVE_GARLAND = register(new BlockFestiveGarland());
        TREE_STAR = register(new BlockTreeStar());
        FESTIVE_TABLE = register(new Block(Material.WOOD).setRegistryName("festive_table").setTranslationKey(NewYearMod.MODID + ".festive_table").setCreativeTab(NewYearMod.NEWYEAR_TAB).setHardness(1.5F));
        FESTIVE_CHAIR = register(new Block(Material.WOOD).setRegistryName("festive_chair").setTranslationKey(NewYearMod.MODID + ".festive_chair").setCreativeTab(NewYearMod.NEWYEAR_TAB).setHardness(1.0F));
        DRINK_GLASS_BLOCK = register(new Block(Material.GLASS).setRegistryName("drink_glass_block").setTranslationKey(NewYearMod.MODID + ".drink_glass_block").setCreativeTab(NewYearMod.NEWYEAR_TAB).setHardness(0.3F));
    }

    private static Block register(Block block) {
        BLOCKS.add(block);
        return block;
    }

    @SubscribeEvent
    public static void onRegisterBlocks(RegistryEvent.Register<Block> event) {
        for (Block b : BLOCKS) {
            event.getRegistry().register(b);
        }
    }

    @SubscribeEvent
    public static void onRegisterItems(RegistryEvent.Register<Item> event) {
        for (Block b : BLOCKS) {
            ItemBlock itemBlock = new ItemBlock(b);
            itemBlock.setRegistryName(b.getRegistryName());
            event.getRegistry().register(itemBlock);
        }
    }

    @SubscribeEvent
    public static void onRegisterModels(ModelRegistryEvent event) {
        for (Block b : BLOCKS) {
            ModelLoader.setCustomModelResourceLocation(
                Item.getItemFromBlock(b), 0,
                new ModelResourceLocation(b.getRegistryName(), "inventory")
            );
        }
    }
}
