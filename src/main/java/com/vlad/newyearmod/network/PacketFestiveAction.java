package com.vlad.newyearmod.network;

import com.vlad.newyearmod.events.ServerEventHandler;
import com.vlad.newyearmod.init.ModItems;
import com.vlad.newyearmod.world.StructureBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import java.util.List;

public class PacketFestiveAction implements IMessage {
    public static final int ACTION_GATHER_VILLAGERS = 1;
    public static final int ACTION_DANCE = 2;
    public static final int ACTION_RELEASE_VILLAGERS = 3;
    public static final int ACTION_SIT_VILLAGERS = 4;
    public static final int ACTION_SIT_PLAYER = 5;
    public static final int ACTION_VILLAGERS_LISTEN = 6;
    public static final int ACTION_TOGGLE_SNOW = 7;
    public static final int ACTION_FIREWORKS = 8;
    public static final int ACTION_NEW_YEAR_COUNTDOWN = 9;
    public static final int ACTION_BUILD_TREE = 10;
    public static final int ACTION_BUILD_SNOWMAN = 11;
    public static final int ACTION_BUILD_GINGERBREAD = 12;
    public static final int ACTION_BUILD_NUTCRACKER = 13;
    public static final int ACTION_BUILD_RINK = 14;
    public static final int ACTION_BUILD_TABLE = 15;
    public static final int ACTION_START_SNOWBALLS = 16;
    public static final int ACTION_STOP_SNOWBALLS = 17;
    public static final int ACTION_START_HIDE_SEEK = 18;
    public static final int ACTION_BUILD_PARKOUR = 19;
    public static final int ACTION_BUILD_ONLY_UP = 20;
    public static final int ACTION_STOP_SINGING = 21;

    private int action;
    private int param;

    public PacketFestiveAction() {}

    public PacketFestiveAction(int action, int param) {
        this.action = action;
        this.param = param;
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        action = buf.readInt();
        param = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeInt(action);
        buf.writeInt(param);
    }

    public static class Handler implements IMessageHandler<PacketFestiveAction, IMessage> {
        @Override
        public IMessage onMessage(PacketFestiveAction msg, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().player;
            WorldServer world = player.getServerWorld();
            world.addScheduledTask(() -> handle(player, world, msg.action, msg.param));
            return null;
        }

        private void handle(EntityPlayerMP player, WorldServer world, int action, int param) {
            BlockPos pos = player.getPosition().offset(player.getHorizontalFacing(), 5);
            List<EntityVillager> villagers = world.getEntitiesWithinAABB(
                EntityVillager.class, player.getEntityBoundingBox().grow(35.0D)
            );

            switch (action) {
                case ACTION_GATHER_VILLAGERS:
                    for (int i = 0; i < villagers.size(); i++) {
                        EntityVillager v = villagers.get(i);
                        double angle = (2 * Math.PI * i) / Math.max(1, villagers.size());
                        v.getNavigator().tryMoveToXYZ(
                            player.posX + Math.cos(angle) * 3.0,
                            player.posY,
                            player.posZ + Math.sin(angle) * 3.0,
                            0.75
                        );
                    }
                    player.sendMessage(new TextComponentString("§aЖители идут к вам!"));
                    break;
                case ACTION_DANCE:
                    for (int i = 0; i < villagers.size(); i++) {
                        EntityVillager v = villagers.get(i);
                        v.motionY = 0.35 + (i % 2) * 0.1;
                        v.getEntityData().setBoolean("NY_Dancing", true);
                    }
                    player.sendMessage(new TextComponentString("§dДискотека началась!"));
                    break;
                case ACTION_RELEASE_VILLAGERS:
                    for (EntityVillager v : villagers) {
                        v.getEntityData().setBoolean("NY_Dancing", false);
                        v.getEntityData().setBoolean("NY_Listening", false);
                        double dx = (world.rand.nextBoolean() ? 1 : -1) * (8 + world.rand.nextInt(8));
                        double dz = (world.rand.nextBoolean() ? 1 : -1) * (8 + world.rand.nextInt(8));
                        v.getNavigator().tryMoveToXYZ(v.posX + dx, v.posY, v.posZ + dz, 0.7);
                    }
                    player.sendMessage(new TextComponentString("§eЖители разошлись по своим делам."));
                    break;
                case ACTION_VILLAGERS_LISTEN:
                    boolean enable = param == 1;
                    for (EntityVillager v : villagers) {
                        v.getEntityData().setBoolean("NY_Listening", enable);
                        if (enable) {
                            v.getLookHelper().setLookPositionWithEntity(player, 30.0F, 30.0F);
                        }
                    }
                    player.sendMessage(new TextComponentString(enable ? "§bЖители внимательно слушают вас." : "§7Режим слушания отменён."));
                    break;
                case ACTION_TOGGLE_SNOW:
                    boolean raining = world.getWorldInfo().isRaining();
                    world.getWorldInfo().setRaining(!raining);
                    world.getWorldInfo().setRainTime(raining ? 0 : 12000);
                    player.sendMessage(new TextComponentString(!raining ? "§bСнегопад включён!" : "§eСнегопад выключен."));
                    break;
                case ACTION_FIREWORKS:
                    int count = Math.max(1, Math.min(30, param));
                    for (int i = 0; i < count; i++) {
                        spawnFirework(world, player.posX + (world.rand.nextDouble() - 0.5) * 6, player.posY + 1, player.posZ + (world.rand.nextDouble() - 0.5) * 6);
                    }
                    player.sendMessage(new TextComponentString("§6Запущено салютов: " + count));
                    break;
                case ACTION_NEW_YEAR_COUNTDOWN:
                    world.setWorldTime(18000);
                    world.getWorldInfo().setRaining(true);
                    player.inventory.addItemStackToInventory(new ItemStack(ModItems.SPARKLER, 1));
                    for (int i = 0; i < 8; i++) {
                        spawnFirework(world, player.posX + (world.rand.nextDouble() - 0.5) * 8, player.posY + 1, player.posZ + (world.rand.nextDouble() - 0.5) * 8);
                    }
                    player.sendMessage(new TextComponentString("§c§lС НОВЫМ ГОДОМ! §6§lУРА!"));
                    break;
                case ACTION_BUILD_TREE:
                    StructureBuilder.buildTree(world, pos);
                    player.sendMessage(new TextComponentString("§aНовогодняя ёлка построена!"));
                    break;
                case ACTION_BUILD_SNOWMAN:
                    StructureBuilder.buildBigSnowman(world, pos);
                    player.sendMessage(new TextComponentString("§fБольшой снеговик готов!"));
                    break;
                case ACTION_BUILD_GINGERBREAD:
                    StructureBuilder.buildGingerbreadHouse(world, pos);
                    player.sendMessage(new TextComponentString("§6Пряничный домик построен!"));
                    break;
                case ACTION_BUILD_NUTCRACKER:
                    StructureBuilder.buildNutcrackerHouse(world, pos);
                    player.sendMessage(new TextComponentString("§cДвухэтажный дом Щелкунчика построен!"));
                    break;
                case ACTION_BUILD_RINK:
                    StructureBuilder.buildIceRink(world, pos);
                    player.sendMessage(new TextComponentString("§bКаток с коньками в сундуке готов!"));
                    break;
                case ACTION_BUILD_TABLE:
                    StructureBuilder.buildFestiveTable(world, pos);
                    player.sendMessage(new TextComponentString("§eБольшой новогодний стол накрыт!"));
                    break;
                case ACTION_START_SNOWBALLS:
                    ServerEventHandler.snowballMode = true;
                    player.inventory.addItemStackToInventory(new ItemStack(Items.SNOWBALL, 16));
                    player.inventory.addItemStackToInventory(new ItemStack(ModItems.SNOW_CANNON, 1));
                    player.sendMessage(new TextComponentString("§bИгра в снежки началась! (Без урона, с отбрасыванием)"));
                    break;
                case ACTION_STOP_SNOWBALLS:
                    ServerEventHandler.snowballMode = false;
                    player.sendMessage(new TextComponentString("§7Игра в снежки завершена."));
                    break;
                case ACTION_START_HIDE_SEEK:
                    for (EntityVillager v : villagers) {
                        double dx = (world.rand.nextBoolean() ? 1 : -1) * (15 + world.rand.nextInt(45));
                        double dz = (world.rand.nextBoolean() ? 1 : -1) * (15 + world.rand.nextInt(45));
                        v.getNavigator().tryMoveToXYZ(player.posX + dx, player.posY, player.posZ + dz, 1.0);
                    }
                    player.sendMessage(new TextComponentString("§dПрятки начались! Жители разбегаются на 15-60 блоков!"));
                    break;
                case ACTION_BUILD_PARKOUR:
                    StructureBuilder.buildParkour(world, pos.add(0, 0, 20), param);
                    player.sendMessage(new TextComponentString("§aНовогодний паркур (уровень " + param + ") создан!"));
                    break;
                case ACTION_BUILD_ONLY_UP:
                    StructureBuilder.buildOnlyUp(world, pos.add(0, 0, 25));
                    player.sendMessage(new TextComponentString("§6Башня Only Up с тематическими зонами создана!"));
                    break;
                case ACTION_STOP_SINGING:
                    player.sendMessage(new TextComponentString("§7Пение остановлено."));
                    break;
                default:
                    break;
            }
        }

        private void spawnFirework(WorldServer world, double x, double y, double z) {
            ItemStack fw = new ItemStack(Items.FIREWORKS);
            NBTTagCompound tag = new NBTTagCompound();
            NBTTagCompound fireworks = new NBTTagCompound();
            NBTTagList explosions = new NBTTagList();
            NBTTagCompound exp = new NBTTagCompound();
            exp.setBoolean("Flicker", true);
            exp.setBoolean("Trail", true);
            exp.setByte("Type", (byte) world.rand.nextInt(5));
            exp.setIntArray("Colors", new int[]{0xFF3333, 0x33FF55, 0xFFD700, 0x33CCFF});
            explosions.appendTag(exp);
            fireworks.setTag("Explosions", explosions);
            fireworks.setByte("Flight", (byte) (1 + world.rand.nextInt(2)));
            tag.setTag("Fireworks", fireworks);
            fw.setTagCompound(tag);
            world.spawnEntity(new EntityFireworkRocket(world, x, y, z, fw));
        }
    }
}
