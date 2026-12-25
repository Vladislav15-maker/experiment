package com.vlad.newyearmod.events;

import com.vlad.newyearmod.init.ModBlocks;
import com.vlad.newyearmod.init.ModItems;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.Random;

public class ServerEventHandler {
    public static boolean snowballMode = false;

    @SubscribeEvent
    public void onVillagerSpawn(EntityJoinWorldEvent event) {
        if (!event.getWorld().isRemote && event.getEntity() instanceof EntityVillager) {
            EntityVillager v = (EntityVillager) event.getEntity();
            if (!v.getEntityData().getBoolean("NY_Dressed")) {
                Random r = event.getWorld().rand;
                Item[] hats = new Item[]{ModItems.SANTA_HAT, ModItems.REINDEER_EARS, ModItems.TWISTED_HAT};
                v.setItemStackToSlot(EntityEquipmentSlot.HEAD, new ItemStack(hats[r.nextInt(hats.length)]));
                v.setItemStackToSlot(EntityEquipmentSlot.CHEST, new ItemStack(ModItems.FESTIVE_SWEATER));
                v.getEntityData().setBoolean("NY_Dressed", true);
            }
        }
    }

    @SubscribeEvent
    public void onSnowballHit(LivingAttackEvent event) {
        DamageSource src = event.getSource();
        if (src.getImmediateSource() instanceof EntitySnowball) {
            event.setCanceled(true);
            EntityLivingBase target = event.getEntityLiving();
            EntitySnowball sb = (EntitySnowball) src.getImmediateSource();
            double dx = target.posX - sb.posX;
            double dz = target.posZ - sb.posZ;
            target.knockBack(sb, 0.55F, -dx, -dz);
        }
    }

    @SubscribeEvent
    public void onGiftGive(PlayerInteractEvent.EntityInteract event) {
        if (!event.getWorld().isRemote && event.getTarget() instanceof EntityVillager) {
            ItemStack held = event.getEntityPlayer().getHeldItem(event.getHand());
            if (held.getItem() == Item.getItemFromBlock(ModBlocks.GIFT_BOX)) {
                held.shrink(1);
                EntityPlayer p = event.getEntityPlayer();
                p.sendMessage(new TextComponentString("§aЖитель: §fСпасибо большое за новогодний подарок! С праздником!"));
                event.setCanceled(true);
            }
        }
    }
}
