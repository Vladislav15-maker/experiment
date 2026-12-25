package com.vlad.newyearmod.blocks;

import com.vlad.newyearmod.NewYearMod;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockTreeStar extends Block {
    public BlockTreeStar() {
        super(Material.GLASS);
        setRegistryName("tree_star");
        setTranslationKey(NewYearMod.MODID + ".tree_star");
        setCreativeTab(NewYearMod.NEWYEAR_TAB);
        setLightLevel(1.0F);
        setHardness(0.2F);
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) { return false; }

    @Override
    public boolean isFullCube(IBlockState state) { return false; }

    @SideOnly(Side.CLIENT)
    @Override
    public BlockRenderLayer getRenderLayer() { return BlockRenderLayer.CUTOUT; }
}
