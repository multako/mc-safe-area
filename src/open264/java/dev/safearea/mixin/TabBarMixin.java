package dev.safearea.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.safearea.Layout;
import dev.safearea.SafeArea;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.tabs.MenuTabBar;
import net.minecraft.client.gui.layouts.FrameLayout;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Moves the category tabs (Create World, Statistics) down into the safe area. */
@Mixin(MenuTabBar.class)
public class TabBarMixin {
    @WrapOperation(method = "arrangeElements", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/layouts/FrameLayout;setY(I)V"))
    private void safearea$moveTabs(FrameLayout layout, int y, Operation<Void> original) {
        Screen screen = SafeArea.currentScreen;
        // Only the game's own screens, as with other menus.
        if (screen != null && screen.getClass().getName().startsWith("net.minecraft.")) {
            y += Layout.move(screen.height, SafeArea.settings.height, SafeArea.settings.offsetY, 1);
            // The bar's own position decides which clicks reach the tabs, so move it too.
            ((AbstractWidget) (Object) this).setY(y);
        }
        original.call(layout, y);
    }
}
