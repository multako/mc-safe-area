package dev.safearea.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.safearea.Layout;
import dev.safearea.SafeArea;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.contextualbar.LocatorBar;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(LocatorBar.class)
public class LocatorMixin {
    @WrapMethod(method = "extractRenderState")
    private void safearea$moveDots(GuiGraphicsExtractor graphics, DeltaTracker delta, Operation<Void> original) {
        var pose = graphics.pose();
        pose.pushMatrix();
        pose.translate(SafeArea.dx(graphics.guiWidth(), Layout.Anchor.BOTTOM),
                SafeArea.dy(graphics.guiHeight(), Layout.Anchor.BOTTOM));
        try {
            original.call(graphics, delta);
        } finally {
            pose.popMatrix();
        }
    }
}
