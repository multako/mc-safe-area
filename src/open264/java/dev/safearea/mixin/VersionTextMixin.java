package dev.safearea.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.safearea.Layout;
import dev.safearea.SafeArea;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** The version line is drawn as plain text, not a widget. require = 0: skip quietly if it differs. */
@Mixin(TitleScreen.class)
public class VersionTextMixin {
    @WrapOperation(method = "extractRenderState", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;text(Lnet/minecraft/client/gui/Font;Ljava/lang/String;III)V"))
    private void safearea$moveVersion(GuiGraphicsExtractor graphics, Font font, String text, int x, int y, int color,
                                      Operation<Void> original) {
        original.call(graphics, font, text,
                x + SafeArea.dx(graphics.guiWidth(), Layout.Anchor.BOTTOM_LEFT),
                y + SafeArea.dy(graphics.guiHeight(), Layout.Anchor.BOTTOM_LEFT), color);
    }
}
