package dev.safearea.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.safearea.Layout;
import dev.safearea.Shift;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Gui.class)
public class GuiMixin {
    @WrapMethod(method = "renderHotbarAndDecorations(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V")
    private void safearea$renderHotbarAndDecorations0(GuiGraphics graphics, DeltaTracker delta, Operation<Void> original) {
        Shift.draw(graphics, Layout.Anchor.BOTTOM, () -> original.call(graphics, delta));
    }

    @WrapMethod(method = "renderExperienceLevel(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V")
    private void safearea$renderExperienceLevel1(GuiGraphics graphics, DeltaTracker delta, Operation<Void> original) {
        Shift.draw(graphics, Layout.Anchor.BOTTOM, () -> original.call(graphics, delta));
    }

    @WrapMethod(method = "renderOverlayMessage(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V")
    private void safearea$renderOverlayMessage2(GuiGraphics graphics, DeltaTracker delta, Operation<Void> original) {
        Shift.draw(graphics, Layout.Anchor.BOTTOM, () -> original.call(graphics, delta));
    }

    @WrapMethod(method = "renderEffects(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V")
    private void safearea$renderEffects3(GuiGraphics graphics, DeltaTracker delta, Operation<Void> original) {
        Shift.draw(graphics, Layout.Anchor.TOP_RIGHT, () -> original.call(graphics, delta));
    }

    @WrapMethod(method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V")
    private void safearea$renderScoreboardSidebar4(GuiGraphics graphics, DeltaTracker delta, Operation<Void> original) {
        Shift.draw(graphics, Layout.Anchor.RIGHT, () -> original.call(graphics, delta));
    }

    @WrapMethod(method = "renderChat(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V")
    private void safearea$renderChat5(GuiGraphics graphics, DeltaTracker delta, Operation<Void> original) {
        Shift.draw(graphics, Layout.Anchor.BOTTOM_LEFT, () -> original.call(graphics, delta));
    }

    @WrapMethod(method = "renderTabList(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V")
    private void safearea$renderTabList6(GuiGraphics graphics, DeltaTracker delta, Operation<Void> original) {
        Shift.draw(graphics, Layout.Anchor.TOP, () -> original.call(graphics, delta));
    }
}
