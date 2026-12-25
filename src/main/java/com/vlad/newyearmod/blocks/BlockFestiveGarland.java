package com.vlad.newyearmod.blocks;

import com.vlad.newyearmod.NewYearMod;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockFestiveGarland extends Block {
    public BlockFestiveGarland() {
        super(Material.CIRCUITS);
        setRegistryName("festive_garland");
        setTranslationKey(NewYearMod.MODID + ".festive_garland");
        setCreativeTab(NewYearMod.NEWYEAR_TAB);
        setLightLevel(1.0F);
        setHardness(0.1F);
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) { return false; }

    @Override
    public boolean isFullCube(IBlockState state) { return false; }

    @SideOnly(Side.CLIENT)
    @Override
    public BlockRenderLayer getRenderLayer() { return BlockRenderLayer.CUTOUT; }
}
