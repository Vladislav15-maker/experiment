package com.vlad.newyearmod.items;

import com.vlad.newyearmod.NewYearMod;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;

import javax.annotation.Nullable;
import java.util.List;

public class ItemDrinkBottle extends Item {
    private final int maxSips;
    private final boolean fizzy;

    public ItemDrinkBottle(String name, int maxSips, boolean fizzy) {
        this.maxSips = maxSips;
        this.fizzy = fizzy;
        setRegistryName(name);
        setTranslationKey(NewYearMod.MODID + "." + name);
        setCreativeTab(NewYearMod.NEWYEAR_TAB);
        setMaxStackSize(1);
    }

    private int getSips(ItemStack stack) {
        if (stack.getTagCompound() == null || !stack.getTagCompound().hasKey("Sips")) {
            return maxSips;
        }
        return stack.getTagCompound().getInteger("Sips");
    }

    @Override
    public void addInformation(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
        tooltip.add("§bОсталось глотков: " + getSips(stack) + "/" + maxSips);
        tooltip.add("§7Можно пить самому или разливать в стаканы.");
    }

    @Override
    public EnumAction getItemUseAction(ItemStack stack) {
        return EnumAction.DRINK;
    }

    @Override
    public int getMaxItemUseDuration(ItemStack stack) {
        return 28;
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
        playerIn.setActiveHand(handIn);
        if (fizzy && !worldIn.isRemote) {
            worldIn.playSound(null, playerIn.getPosition(), SoundEvents.BLOCK_LAVA_POP, SoundCategory.PLAYERS, 0.25F, 1.8F);
        }
        return new ActionResult<>(EnumActionResult.SUCCESS, playerIn.getHeldItem(handIn));
    }

    @Override
    public ItemStack onItemUseFinish(ItemStack stack, World worldIn, EntityLivingBase entityLiving) {
        if (!worldIn.isRemote) {
            int sips = getSips(stack) - 1;
            NBTTagCompound tag = stack.getTagCompound();
            if (tag == null) {
                tag = new NBTTagCompound();
                stack.setTagCompound(tag);
            }
            if (sips <= 0) {
                stack.shrink(1);
            } else {
                tag.setInteger("Sips", sips);
            }
        }
        return stack;
    }
}
