package dev.safearea;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

final class Opener {
    static final boolean CHAT_TOGGLE = false;

    static void show(Minecraft client, Screen screen) {
        client.gui.setScreen(screen);
    }
}
