package com.vlad.newyearmod;

import com.vlad.newyearmod.init.ModBlocks;
import com.vlad.newyearmod.init.ModItems;
import com.vlad.newyearmod.network.PacketHandler;
import com.vlad.newyearmod.proxy.CommonProxy;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;

@Mod(modid = NewYearMod.MODID, name = NewYearMod.NAME, version = NewYearMod.VERSION)
public class NewYearMod {
    public static final String MODID = "newyearmod";
    public static final String NAME = "New Year Festive Mod";
    public static final String VERSION = "1.0.0";

    @Mod.Instance(MODID)
    public static NewYearMod instance;

    @SidedProxy(
        clientSide = "com.vlad.newyearmod.proxy.ClientProxy",
        serverSide = "com.vlad.newyearmod.proxy.CommonProxy"
    )
    public static CommonProxy proxy;

    public static Logger logger;

    public static final CreativeTabs NEWYEAR_TAB = new CreativeTabs("newyear_tab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModBlocks.GIFT_BOX);
        }
    };

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        logger = event.getModLog();
        ModBlocks.init();
        ModItems.init();
        PacketHandler.init();
        proxy.preInit(event);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
    }
}
