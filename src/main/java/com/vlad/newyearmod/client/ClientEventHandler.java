package com.vlad.newyearmod.client;

import com.vlad.newyearmod.client.gui.GuiNewYearMenu;
import com.vlad.newyearmod.client.gui.GuiVillagerDialog;
import com.vlad.newyearmod.network.PacketFestiveAction;
import com.vlad.newyearmod.network.PacketHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;

import java.util.Comparator;
import java.util.List;

public class ClientEventHandler {
    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.player == null || mc.world == null || mc.currentScreen != null) return;

        if (KeyBindings.KEY_MENU.isPressed()) {
            mc.displayGuiScreen(new GuiNewYearMenu());
        } else if (KeyBindings.KEY_TALK.isPressed()) {
            List<EntityVillager> villagers = mc.world.getEntitiesWithinAABB(
                EntityVillager.class, mc.player.getEntityBoundingBox().grow(8.0D)
            );
            if (!villagers.isEmpty()) {
                villagers.sort(Comparator.comparingDouble(v -> v.getDistanceSq(mc.player)));
                mc.displayGuiScreen(new GuiVillagerDialog(villagers.get(0)));
            }
        } else if (KeyBindings.KEY_SIT.isPressed()) {
            PacketHandler.INSTANCE.sendToServer(new PacketFestiveAction(PacketFestiveAction.ACTION_SIT_PLAYER, 0));
        } else if (KeyBindings.KEY_LISTEN.isPressed()) {
            PacketHandler.INSTANCE.sendToServer(new PacketFestiveAction(PacketFestiveAction.ACTION_VILLAGERS_LISTEN, 1));
        }
    }
}
