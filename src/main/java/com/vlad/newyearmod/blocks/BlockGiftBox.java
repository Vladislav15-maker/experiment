package com.vlad.newyearmod.blocks;

import com.vlad.newyearmod.NewYearMod;
import com.vlad.newyearmod.init.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Random;

public class BlockGiftBox extends Block {
    public BlockGiftBox() {
        super(Material.CLOTH);
        setRegistryName("gift_box");
        setTranslationKey(NewYearMod.MODID + ".gift_box");
        setCreativeTab(NewYearMod.NEWYEAR_TAB);
        setHardness(0.5F);
    }

    @Override
    public void addInformation(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
        tooltip.add("§6Поставьте на землю и сломайте, чтобы получить сюрприз!");
        tooltip.add("§aИли подарите жителю — он поблагодарит вас.");
    }

    @Override
    public void breakBlock(World worldIn, BlockPos pos, IBlockState state) {
        if (!worldIn.isRemote) {
            Random r = worldIn.rand;
            ItemStack drop;
            switch (r.nextInt(10)) {
                case 0: drop = new ItemStack(Items.DIAMOND_PICKAXE); break;
                case 1: drop = new ItemStack(ModItems.SPARKLER, 3); break;
                case 2: drop = new ItemStack(ModItems.FROST_STAFF); break;
                case 3: drop = new ItemStack(ModItems.SANTA_HAT); break;
                case 4: drop = new ItemStack(ModItems.REINDEER_EARS); break;
                case 5: drop = new ItemStack(ModItems.FESTIVE_SWEATER); break;
                case 6: drop = new ItemStack(ModItems.SKATES_BOOTS); break;
                case 7: drop = new ItemStack(ModItems.CHAMPAGNE_BOTTLE); break;
                case 8: drop = new ItemStack(ModItems.TANGERINE, 4); break;
                default: drop = new ItemStack(ModItems.SNOW_CANNON); break;
            }
            spawnAsEntity(worldIn, pos, drop);
        }
        super.breakBlock(worldIn, pos, state);
    }

    @Override
    public Item getItemDropped(IBlockState state, Random rand, int fortune) {
        return Items.AIR;
    }
}
