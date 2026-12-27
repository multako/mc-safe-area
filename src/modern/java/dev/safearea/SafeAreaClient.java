package dev.safearea;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;

public class SafeAreaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        TitleMenu.register();
        HudHook.move(VanillaHudElements.SPECTATOR_MENU, Layout.Anchor.BOTTOM);
        HudHook.move(VanillaHudElements.HOTBAR, Layout.Anchor.BOTTOM);
        HudHook.move(VanillaHudElements.ARMOR_BAR, Layout.Anchor.BOTTOM);
        HudHook.move(VanillaHudElements.HEALTH_BAR, Layout.Anchor.BOTTOM);
        HudHook.move(VanillaHudElements.FOOD_BAR, Layout.Anchor.BOTTOM);
        HudHook.move(VanillaHudElements.AIR_BAR, Layout.Anchor.BOTTOM);
        HudHook.move(VanillaHudElements.MOUNT_HEALTH, Layout.Anchor.BOTTOM);
        HudHook.move(VanillaHudElements.INFO_BAR, Layout.Anchor.BOTTOM);
        HudHook.move(VanillaHudElements.EXPERIENCE_LEVEL, Layout.Anchor.BOTTOM);
        HudHook.move(VanillaHudElements.HELD_ITEM_TOOLTIP, Layout.Anchor.BOTTOM);
        HudHook.move(VanillaHudElements.SPECTATOR_TOOLTIP, Layout.Anchor.BOTTOM);
        HudHook.move(VanillaHudElements.OVERLAY_MESSAGE, Layout.Anchor.BOTTOM);
        HudHook.move(VanillaHudElements.BOSS_BAR, Layout.Anchor.TOP);
        HudHook.move(VanillaHudElements.PLAYER_LIST, Layout.Anchor.TOP);
        HudHook.move(VanillaHudElements.MOB_EFFECTS, Layout.Anchor.TOP_RIGHT);
        HudHook.move(VanillaHudElements.SCOREBOARD, Layout.Anchor.RIGHT);
        HudHook.move(VanillaHudElements.CHAT, Layout.Anchor.BOTTOM_LEFT);
        HudHook.move(VanillaHudElements.SUBTITLES, Layout.Anchor.BOTTOM_RIGHT);

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, access) ->
                dispatcher.register(ClientCommands.literal("safearea").executes(context -> {
                    SafeArea.openRequested = true;
                    return 1;
                })));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (SafeArea.openRequested) {
                SafeArea.openRequested = false;
                Opener.show(client, new SafeAreaScreen(null));
            }
        });
    }
}
