package com.vlad.newyearmod.items;

import com.vlad.newyearmod.NewYearMod;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

import javax.annotation.Nullable;
import java.util.List;

public class ItemSimpleTooltip extends Item {
    private final String tip;

    public ItemSimpleTooltip(String name, String tip) {
        this.tip = tip;
        setRegistryName(name);
        setTranslationKey(NewYearMod.MODID + "." + name);
        setCreativeTab(NewYearMod.NEWYEAR_TAB);
    }

    @Override
    public void addInformation(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
        tooltip.add(tip);
    }
}
