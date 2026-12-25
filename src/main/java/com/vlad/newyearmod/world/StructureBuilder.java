package com.vlad.newyearmod.world;

import com.vlad.newyearmod.init.ModBlocks;
import com.vlad.newyearmod.init.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockPlanks;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class StructureBuilder {
    public static void buildTree(World world, BlockPos base) {
        // 12-block tall spruce tree with balanced ornaments and glowing star
        for (int y = 0; y < 11; y++) {
            world.setBlockState(base.up(y), Blocks.LOG.getDefaultState());
        }
        int[] radii = {4, 4, 3, 3, 2, 2, 1, 1, 0};
        EnumDyeColor[] colors = {EnumDyeColor.RED, EnumDyeColor.YELLOW, EnumDyeColor.LIGHT_BLUE, EnumDyeColor.MAGENTA};
        for (int i = 0; i < radii.length; i++) {
            int y = i + 2;
            int r = radii[i];
            for (int dx = -r; dx <= r; dx++) {
                for (int dz = -r; dz <= r; dz++) {
                    if (dx == 0 && dz == 0 && y < 11) continue;
                    if (Math.abs(dx) + Math.abs(dz) <= r + 1) {
                        BlockPos lp = base.add(dx, y, dz);
                        if ((Math.abs(dx) == r || Math.abs(dz) == r) && ((dx + dz + i) % 3 == 0)) {
                            world.setBlockState(lp, Blocks.WOOL.getStateFromMeta(colors[(i + Math.abs(dx)) % colors.length].getMetadata()));
                        } else {
                            world.setBlockState(lp, Blocks.LEAVES.getDefaultState()
                                .withProperty(BlockOldLeaf.VARIANT, BlockPlanks.EnumType.SPRUCE));
                        }
                    }
                }
            }
        }
        world.setBlockState(base.up(11), ModBlocks.TREE_STAR.getDefaultState());
        // Presents around the base
        world.setBlockState(base.add(2, 0, 0), ModBlocks.GIFT_BOX.getDefaultState());
        world.setBlockState(base.add(-2, 0, 1), ModBlocks.GIFT_BOX.getDefaultState());
        world.setBlockState(base.add(1, 0, -2), ModBlocks.GIFT_BOX.getDefaultState());
    }

    public static void buildBigSnowman(World world, BlockPos base) {
        // Three rounded tiers of snow + face
        buildSphere(world, base.up(2), 2, Blocks.SNOW);
        buildSphere(world, base.up(6), 2, Blocks.SNOW);
        buildSphere(world, base.up(9), 1, Blocks.SNOW);
        world.setBlockState(base.add(0, 9, 2), Blocks.WOOL.getStateFromMeta(EnumDyeColor.ORANGE.getMetadata())); // carrot nose
        world.setBlockState(base.add(-1, 10, 1), Blocks.COAL_BLOCK.getDefaultState());
        world.setBlockState(base.add(1, 10, 1), Blocks.COAL_BLOCK.getDefaultState());
        world.setBlockState(base.add(0, 11, 0), Blocks.WOOL.getStateFromMeta(EnumDyeColor.RED.getMetadata()));
    }

    private static void buildSphere(World world, BlockPos center, int r, Block block) {
        for (int dx = -r; dx <= r; dx++) {
            for (int dy = -r; dy <= r; dy++) {
                for (int dz = -r; dz <= r; dz++) {
                    if (dx * dx + dy * dy + dz * dz <= r * r + 1) {
                        world.setBlockState(center.add(dx, dy, dz), block.getDefaultState());
                    }
                }
            }
        }
    }

    public static void buildGingerbreadHouse(World world, BlockPos base) {
        for (int x = -3; x <= 3; x++) {
            for (int z = -3; z <= 3; z++) {
                world.setBlockState(base.add(x, 0, z), Blocks.PLANKS.getStateFromMeta(1));
                for (int y = 1; y <= 4; y++) {
                    boolean wall = Math.abs(x) == 3 || Math.abs(z) == 3;
                    if (wall) {
                        world.setBlockState(base.add(x, y, z), (y == 4 ? ModBlocks.FESTIVE_GARLAND : Blocks.HARDENED_CLAY).getDefaultState());
                    } else {
                        world.setBlockToAir(base.add(x, y, z));
                    }
                }
                world.setBlockState(base.add(x, 5, z), Blocks.SNOW.getDefaultState());
            }
        }
        world.setBlockToAir(base.add(0, 1, 3));
        world.setBlockToAir(base.add(0, 2, 3));
        placeChest(world, base.add(0, 1, -2), new ItemStack(ModItems.FESTIVE_COOKIE, 8), new ItemStack(ModBlocks.GIFT_BOX, 2));
    }

    public static void buildNutcrackerHouse(World world, BlockPos base) {
        for (int floor = 0; floor < 2; floor++) {
            int y0 = floor * 4;
            for (int x = -4; x <= 4; x++) {
                for (int z = -4; z <= 4; z++) {
                    world.setBlockState(base.add(x, y0, z), Blocks.PLANKS.getStateFromMeta(1));
                    for (int y = 1; y <= 3; y++) {
                        boolean wall = Math.abs(x) == 4 || Math.abs(z) == 4;
                        if (wall) {
                            world.setBlockState(base.add(x, y0 + y, z), Blocks.WOOL.getStateFromMeta(
                                (floor == 0 ? EnumDyeColor.RED : EnumDyeColor.GREEN).getMetadata()
                            ));
                        } else {
                            world.setBlockToAir(base.add(x, y0 + y, z));
                        }
                    }
                }
            }
        }
        for (int x = -4; x <= 4; x++) {
            for (int z = -4; z <= 4; z++) {
                world.setBlockState(base.add(x, 8, z), ModBlocks.FESTIVE_GARLAND.getDefaultState());
            }
        }
        world.setBlockToAir(base.add(0, 1, 4));
        world.setBlockToAir(base.add(0, 2, 4));
        placeChest(world, base.add(2, 5, 2), new ItemStack(ModBlocks.GIFT_BOX, 3), new ItemStack(ModItems.FROST_STAFF, 1));
    }

    public static void buildIceRink(World world, BlockPos base) {
        int r = 6;
        for (int dx = -r; dx <= r; dx++) {
            for (int dz = -r; dz <= r; dz++) {
                int d2 = dx * dx + dz * dz;
                if (d2 <= r * r) {
                    world.setBlockState(base.add(dx, 0, dz), Blocks.PACKED_ICE.getDefaultState());
                    if (d2 >= (r - 1) * (r - 1) && !(dx == 0 && dz > 0)) {
                        world.setBlockState(base.add(dx, 1, dz), Blocks.OAK_FENCE.getDefaultState());
                    }
                }
            }
        }
        placeChest(world, base.add(2, 1, r - 2), new ItemStack(ModItems.SKATES_BOOTS, 4), new ItemStack(ModItems.SPARKLER, 4));
    }

    public static void buildFestiveTable(World world, BlockPos base) {
        for (int x = -3; x <= 3; x++) {
            for (int z = -1; z <= 1; z++) {
                world.setBlockState(base.add(x, 0, z), ModBlocks.FESTIVE_TABLE.getDefaultState());
            }
            world.setBlockState(base.add(x, 0, -2), ModBlocks.FESTIVE_CHAIR.getDefaultState());
            world.setBlockState(base.add(x, 0, 2), ModBlocks.FESTIVE_CHAIR.getDefaultState());
        }
        world.setBlockState(base.add(0, 1, 0), ModBlocks.GIFT_BOX.getDefaultState());
        world.setBlockState(base.add(-2, 1, 0), ModBlocks.DRINK_GLASS_BLOCK.getDefaultState());
        world.setBlockState(base.add(2, 1, 0), ModBlocks.DRINK_GLASS_BLOCK.getDefaultState());
    }

    public static void buildParkour(World world, BlockPos base, int level) {
        int steps = 10 + level * 5;
        int gap = Math.min(3, 1 + level / 2);
        for (int i = 0; i < steps; i++) {
            BlockPos p = base.add(i * gap, (i % 2 == 0) ? i / 2 : (i / 2 + 1), (i % 3) - 1);
            world.setBlockState(p, (i % 2 == 0 ? Blocks.SNOW : Blocks.PACKED_ICE).getDefaultState());
            if (i % 4 == 0) {
                world.setBlockState(p.up(), ModBlocks.FESTIVE_GARLAND.getDefaultState());
            }
        }
        world.setBlockState(base.add(steps * gap, steps / 2, 0), ModBlocks.GIFT_BOX.getDefaultState());
    }

    public static void buildOnlyUp(World world, BlockPos base) {
        int height = 60;
        for (int y = 0; y < height; y += 3) {
            int xOff = (int) (Math.sin(y * 0.4) * 5);
            int zOff = (int) (Math.cos(y * 0.4) * 5);
            Block b = (y < 20) ? Blocks.SNOW : (y < 40 ? Blocks.HARDENED_CLAY : Blocks.PACKED_ICE);
            world.setBlockState(base.add(xOff, y, zOff), b.getDefaultState());
            if (y % 12 == 0) {
                world.setBlockState(base.add(xOff, y + 1, zOff), ModBlocks.FESTIVE_GARLAND.getDefaultState());
            }
        }
        world.setBlockState(base.add(0, height + 1, 0), ModBlocks.TREE_STAR.getDefaultState());
        placeChest(world, base.add(0, height + 2, 0), new ItemStack(ModBlocks.GIFT_BOX, 5), new ItemStack(Items.DIAMOND, 10));
    }

    private static void placeChest(World world, BlockPos pos, ItemStack... items) {
        world.setBlockState(pos, Blocks.CHEST.getDefaultState());
        TileEntityChest te = (TileEntityChest) world.getTileEntity(pos);
        if (te != null) {
            for (int i = 0; i < items.length && i < te.getSizeInventory(); i++) {
                te.setInventorySlotContents(i, items[i]);
            }
        }
    }
}
