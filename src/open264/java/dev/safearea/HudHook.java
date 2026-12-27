package dev.safearea;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

/** 26.4: elements take only the extractor, and have a separate update step that must be passed on. */
final class HudHook {
    static void move(Identifier id, Layout.Anchor anchor) {
        HudElementRegistry.replaceElement(id, original -> new HudElement() {
            @Override
            public void update(DeltaTracker delta) {
                original.update(delta);
            }

            @Override
            public void extractRenderState(GuiGraphicsExtractor graphics) {
                var pose = graphics.pose();
                pose.pushMatrix();
                pose.translate(SafeArea.dx(graphics.guiWidth(), anchor), SafeArea.dy(graphics.guiHeight(), anchor));
                try {
                    original.extractRenderState(graphics);
                } finally {
                    pose.popMatrix();
                }
            }
        });
    }
}
