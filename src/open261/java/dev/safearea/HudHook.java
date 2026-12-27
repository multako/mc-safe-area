package dev.safearea;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.resources.Identifier;

final class HudHook {
    static void move(Identifier id, Layout.Anchor anchor) {
        HudElementRegistry.replaceElement(id, original -> (graphics, delta) -> {
            var pose = graphics.pose();
            pose.pushMatrix();
            pose.translate(SafeArea.dx(graphics.guiWidth(), anchor), SafeArea.dy(graphics.guiHeight(), anchor));
            try {
                original.extractRenderState(graphics, delta);
            } finally {
                pose.popMatrix();
            }
        });
    }
}
