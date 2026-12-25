package com.vlad.newyearmod.items;

import com.vlad.newyearmod.NewYearMod;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;

import javax.annotation.Nullable;
import java.util.List;

public class ItemSparkler extends Item {
    public ItemSparkler() {
        setRegistryName("sparkler");
        setTranslationKey(NewYearMod.MODID + ".sparkler");
        setCreativeTab(NewYearMod.NEWYEAR_TAB);
        setMaxStackSize(16);
    }

    @Override
    public void addInformation(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
        tooltip.add("§eПКМ: зажечь бенгальский огонь.");
        tooltip.add("§6Горит ярким бело-оранжевым пламенем и сгорает.");
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
        ItemStack stack = playerIn.getHeldItem(handIn);
        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null) {
            tag = new NBTTagCompound();
            stack.setTagCompound(tag);
        }
        if (!tag.getBoolean("Lit")) {
            tag.setBoolean("Lit", true);
            tag.setInteger("BurnTicks", 200);
            worldIn.playSound(null, playerIn.getPosition(), SoundEvents.ITEM_FLINTANDSTEEL_USE, SoundCategory.PLAYERS, 0.7F, 1.4F);
        }
        return new ActionResult<>(EnumActionResult.SUCCESS, stack);
    }

    @Override
    public void onUpdate(ItemStack stack, World worldIn, Entity entityIn, int itemSlot, boolean isSelected) {
        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null || !tag.getBoolean("Lit")) return;

        int ticks = tag.getInteger("BurnTicks") - 1;
        if (worldIn.isRemote && isSelected && ticks % 2 == 0) {
            double x = entityIn.posX + (worldIn.rand.nextDouble() - 0.5) * 0.4;
            double y = entityIn.posY + 1.3 + (worldIn.rand.nextDouble() - 0.5) * 0.2;
            double z = entityIn.posZ + (worldIn.rand.nextDouble() - 0.5) * 0.4;
            worldIn.spawnParticle(EnumParticleTypes.FIREWORKS_SPARK, x, y, z, 0, 0.03, 0);
            worldIn.spawnParticle(EnumParticleTypes.FLAME, x, y, z, 0, 0.01, 0);
        }
        if (!worldIn.isRemote) {
            if (ticks <= 0) {
                stack.shrink(1);
            } else {
                tag.setInteger("BurnTicks", ticks);
            }
        }
    }
}
