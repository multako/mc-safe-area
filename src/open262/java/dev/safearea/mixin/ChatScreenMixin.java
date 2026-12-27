package dev.safearea.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.safearea.Layout;
import dev.safearea.SafeArea;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatScreen.class)
public abstract class ChatScreenMixin extends Screen {
    @Shadow protected EditBox input;

    private ChatScreenMixin(Component title) {
        super(title);
    }

    @Unique
    private int safearea$dx() {
        return SafeArea.settings.moveTypingChat ? SafeArea.dx(width, Layout.Anchor.BOTTOM_LEFT) : 0;
    }

    @Unique
    private int safearea$dy() {
        return SafeArea.settings.moveTypingChat ? SafeArea.dy(height, Layout.Anchor.BOTTOM_LEFT) : 0;
    }

    /** Total width lost to the two side margins. */
    @Unique
    private int safearea$trim() {
        return SafeArea.settings.moveTypingChat ? 2 * Layout.inset(width, SafeArea.settings.width) : 0;
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void safearea$narrowInput(CallbackInfo ci) {
        input.setWidth(width - 4 - safearea$trim());
    }

    @WrapMethod(method = "extractRenderState")
    private void safearea$draw(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a, Operation<Void> original) {
        int dx = safearea$dx();
        int dy = safearea$dy();
        var pose = graphics.pose();
        pose.pushMatrix();
        pose.translate(dx, dy);
        try {
            original.call(graphics, mouseX - dx, mouseY - dy, a);
        } finally {
            pose.popMatrix();
        }
    }

    @WrapOperation(method = "extractRenderState", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V"))
    private void safearea$narrowBar(GuiGraphicsExtractor graphics, int x1, int y1, int x2, int y2, int color,
                                    Operation<Void> original) {
        original.call(graphics, x1, y1, x2 - safearea$trim(), y2, color);
    }

    @WrapMethod(method = "mouseClicked")
    private boolean safearea$click(MouseButtonEvent event, boolean doubleClick, Operation<Boolean> original) {
        var moved = new MouseButtonEvent(event.x() - safearea$dx(), event.y() - safearea$dy(), event.buttonInfo());
        return original.call(moved, doubleClick);
    }

    @WrapMethod(method = "mouseScrolled")
    private boolean safearea$scroll(double x, double y, double scrollX, double scrollY, Operation<Boolean> original) {
        return original.call(x - safearea$dx(), y - safearea$dy(), scrollX, scrollY);
    }
}
