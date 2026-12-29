package dev.safearea;

import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.TitleScreen;

/** Pulls the title screen's edge widgets (such as the copyright line) into the safe area. */
final class TitleMenu {
    private static final int EDGE = 12;

    static void register() {
        ScreenEvents.BEFORE_INIT.register((client, screen, width, height) -> SafeArea.currentScreen = screen);
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (!(screen instanceof TitleScreen)) return;
            for (Object child : screen.children()) {
                if (!(child instanceof AbstractWidget widget)) continue;
                int x = widget.getX();
                int y = widget.getY();
                int dirX = x <= EDGE ? 1 : x + widget.getWidth() >= width - EDGE ? -1 : 0;
                int dirY = y <= EDGE ? 1 : y + widget.getHeight() >= height - EDGE ? -1 : 0;
                if (dirX != 0) widget.setX(x + Layout.move(width, SafeArea.settings.width, SafeArea.settings.offsetX, dirX));
                if (dirY != 0) widget.setY(y + Layout.move(height, SafeArea.settings.height, SafeArea.settings.offsetY, dirY));
            }
        });
    }
}
