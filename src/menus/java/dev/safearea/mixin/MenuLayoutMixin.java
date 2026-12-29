package dev.safearea.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.safearea.Layout;
import dev.safearea.SafeArea;
import net.minecraft.client.gui.components.tabs.TabNavigationBar;
import net.minecraft.client.gui.layouts.FrameLayout;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Moves titles, footer buttons and the separator lines inward, vertically only. */
@Mixin(HeaderAndFooterLayout.class)
public class MenuLayoutMixin {
    @Shadow @Final private FrameLayout headerFrame;
    @Shadow @Final private FrameLayout footerFrame;
    @Shadow @Final private Screen screen;
    @Shadow private int headerHeight;
    @Shadow private int footerHeight;

    /** Only the game's own screens. Mod Menu, Sodium and other mods' screens are left alone. */
    @Unique
    private int safearea$margin(int direction) {
        if (!screen.getClass().getName().startsWith("net.minecraft.")) return 0;
        return Math.abs(Layout.move(screen.height, SafeArea.settings.height, SafeArea.settings.offsetY, direction));
    }

    /** On tabbed screens the tab bar is the header, and its bottom edge already sets the height. */
    @Unique
    private boolean safearea$tabbed() {
        return screen.children().stream().anyMatch(child -> child instanceof TabNavigationBar);
    }

    @ModifyReturnValue(method = "getHeaderHeight", at = @At("RETURN"))
    private int safearea$header(int original) {
        return safearea$tabbed() ? original : original + safearea$margin(1);
    }

    @ModifyReturnValue(method = "getFooterHeight", at = @At("RETURN"))
    private int safearea$footer(int original) {
        return original + safearea$margin(-1);
    }

    @Inject(method = "arrangeElements", at = @At("TAIL"))
    private void safearea$place(CallbackInfo ci) {
        if (!screen.getClass().getName().startsWith("net.minecraft.")) return;
        if (!safearea$tabbed()) {
            headerFrame.setY(safearea$margin(1) - (headerFrame.getHeight() - headerHeight) / 2);
        }
        footerFrame.setY(screen.height - footerHeight - safearea$margin(-1)
                - (footerFrame.getHeight() - footerHeight) / 2);
    }
}
