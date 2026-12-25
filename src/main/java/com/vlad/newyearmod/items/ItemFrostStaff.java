package com.vlad.newyearmod.items;

import com.vlad.newyearmod.NewYearMod;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import javax.annotation.Nullable;
import java.util.List;

public class ItemFrostStaff extends Item {
    public ItemFrostStaff() {
        setRegistryName("frost_staff");
        setTranslationKey(NewYearMod.MODID + ".frost_staff");
        setCreativeTab(NewYearMod.NEWYEAR_TAB);
        setMaxStackSize(1);
    }

    @Override
    public void addInformation(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
        tooltip.add("§bПКМ: создаёт лёд под ногами на 5 секунд.");
        tooltip.add("§7Перезарядка: 20 секунд.");
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
        ItemStack stack = playerIn.getHeldItem(handIn);
        if (!worldIn.isRemote) {
            BlockPos center = playerIn.getPosition().down();
            for (int dx = -2; dx <= 2; dx++) {
                for (int dz = -2; dz <= 2; dz++) {
                    BlockPos p = center.add(dx, 0, dz);
                    if (worldIn.isAirBlock(p) || worldIn.getBlockState(p).getBlock() == Blocks.WATER) {
                        worldIn.setBlockState(p, Blocks.FROSTED_ICE.getDefaultState());
                        worldIn.scheduleUpdate(p, Blocks.FROSTED_ICE, 100); // ~5 seconds
                    }
                }
            }
            worldIn.playSound(null, playerIn.getPosition(), SoundEvents.BLOCK_GLASS_PLACE, SoundCategory.PLAYERS, 0.8F, 1.5F);
            playerIn.getCooldownTracker().setCooldown(this, 400); // 20 seconds
        }
        return new ActionResult<>(EnumActionResult.SUCCESS, stack);
    }
}
