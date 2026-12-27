package dev.safearea;

import net.minecraft.client.gui.GuiGraphics;

public final class Shift {
    private Shift() {}

    public static void draw(GuiGraphics graphics, Layout.Anchor anchor, Runnable original) {
        var pose = graphics.pose();
        pose.pushPose();
        pose.translate((float) SafeArea.dx(graphics.guiWidth(), anchor),
                (float) SafeArea.dy(graphics.guiHeight(), anchor), 0f);
        try {
            original.run();
        } finally {
            pose.popPose();
        }
    }
}
