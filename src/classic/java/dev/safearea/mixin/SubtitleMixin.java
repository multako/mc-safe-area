package dev.safearea.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.safearea.Layout;
import dev.safearea.Shift;
import net.minecraft.client.gui.components.SubtitleOverlay;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(SubtitleOverlay.class)
public class SubtitleMixin {
    @WrapMethod(method = "render(Lnet/minecraft/client/gui/GuiGraphics;)V")
    private void safearea$render0(GuiGraphics graphics, Operation<Void> original) {
        Shift.draw(graphics, Layout.Anchor.BOTTOM_RIGHT, () -> original.call(graphics));
    }
}
