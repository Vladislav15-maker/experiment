package ru.wintervillage.mod;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ItemTreeKit extends Item {
    private final boolean tall;
    public ItemTreeKit(String id, boolean tall) {
        this.tall = tall;
        setRegistryName(WinterVillage.MODID, id);
        setUnlocalizedName(WinterVillage.MODID + "." + id);
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.DECORATIONS);
        setMaxStackSize(1);
    }
    @Override public EnumActionResult onItemUse(EntityPlayer player, World world, BlockPos clicked, EnumHand hand, EnumFacing face, float hitX, float hitY, float hitZ) {
        BlockPos base = clicked.offset(face);
        ItemStack held = player.getHeldItem(hand);
        int height = (tall ? 9 : 7) + world.rand.nextInt(3);
        if (!player.canPlayerEdit(base, face, held)) return EnumActionResult.FAIL;
        for (int y = 0; y <= height; y++) {
            int radius = y == height ? 0 : Math.max(1, (int)Math.ceil((height - y) / (tall ? 3.1D : 3.5D)));
            for (int dx = -radius; dx <= radius; dx++) for (int dz = -radius; dz <= radius; dz++) {
                if (Math.abs(dx) + Math.abs(dz) > radius + 1) continue;
                if (y == 0 && (dx != 0 || dz != 0)) continue;
                BlockPos at = base.add(dx, y, dz);
                if (y == 0) {
                    if (world.isAirBlock(at) || world.getBlockState(at).getBlock().isReplaceable(world, at)) world.setBlockState(at, Blocks.LOG.getDefaultState().withProperty(net.minecraft.block.BlockOldLog.VARIANT, net.minecraft.block.BlockPlanks.EnumType.SPRUCE), 3);
                    continue;
                }
                boolean trunk = dx == 0 && dz == 0;
                boolean star = y == height;
                IBlockState state;
                if (star) state = Blocks.GLOWSTONE.getDefaultState();
                else if (trunk) state = Blocks.LOG.getDefaultState().withProperty(net.minecraft.block.BlockOldLog.VARIANT, net.minecraft.block.BlockPlanks.EnumType.SPRUCE);
                else if ((Math.abs(dx) == radius || Math.abs(dz) == radius) && world.rand.nextInt(6) == 0) state = world.rand.nextInt(5) == 0 ? Blocks.SEA_LANTERN.getDefaultState() : Blocks.WOOL.getStateFromMeta(world.rand.nextInt(16));
                else state = Blocks.LEAVES.getDefaultState().withProperty(net.minecraft.block.BlockOldLeaf.VARIANT, net.minecraft.block.BlockPlanks.EnumType.SPRUCE).withProperty(net.minecraft.block.BlockLeaves.CHECK_DECAY, false);
                if (world.isAirBlock(at) || world.getBlockState(at).getBlock().isReplaceable(world, at)) world.setBlockState(at, state, 3);
            }
        }
        if (!player.capabilities.isCreativeMode) held.shrink(1);
        world.playSound(player, base, net.minecraft.init.SoundEvents.BLOCK_WOOD_PLACE, SoundCategory.BLOCKS, 1.0F, 0.8F + world.rand.nextFloat() * 0.3F);
        return EnumActionResult.SUCCESS;
    }
}
