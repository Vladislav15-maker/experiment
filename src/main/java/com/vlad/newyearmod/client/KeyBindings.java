package com.vlad.newyearmod.client;

import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import org.lwjgl.input.Keyboard;

public class KeyBindings {
    public static KeyBinding KEY_MENU;
    public static KeyBinding KEY_TALK;
    public static KeyBinding KEY_SIT;
    public static KeyBinding KEY_LISTEN;

    public static void init() {
        KEY_MENU = new KeyBinding("key.newyearmod.menu", Keyboard.KEY_SUBTRACT, "key.categories.newyearmod");
        KEY_TALK = new KeyBinding("key.newyearmod.talk", Keyboard.KEY_ADD, "key.categories.newyearmod");
        KEY_SIT = new KeyBinding("key.newyearmod.sit", Keyboard.KEY_DIVIDE, "key.categories.newyearmod");
        KEY_LISTEN = new KeyBinding("key.newyearmod.listen", Keyboard.KEY_NUMPAD0, "key.categories.newyearmod");

        ClientRegistry.registerKeyBinding(KEY_MENU);
        ClientRegistry.registerKeyBinding(KEY_TALK);
        ClientRegistry.registerKeyBinding(KEY_SIT);
        ClientRegistry.registerKeyBinding(KEY_LISTEN);
    }
}
