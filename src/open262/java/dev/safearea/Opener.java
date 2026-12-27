package dev.safearea;

import net.minecraft.client.Minecraft;

final class Opener {
    static void open(Minecraft client) {
        client.gui.setScreen(new SafeAreaScreen());
    }
}
