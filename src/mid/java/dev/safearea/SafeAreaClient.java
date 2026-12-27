package dev.safearea;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;

public class SafeAreaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        TitleMenu.register();
        move(VanillaHudElements.SPECTATOR_MENU, Layout.Anchor.BOTTOM);
        move(VanillaHudElements.HOTBAR, Layout.Anchor.BOTTOM);
        move(VanillaHudElements.ARMOR_BAR, Layout.Anchor.BOTTOM);
        move(VanillaHudElements.HEALTH_BAR, Layout.Anchor.BOTTOM);
        move(VanillaHudElements.FOOD_BAR, Layout.Anchor.BOTTOM);
        move(VanillaHudElements.AIR_BAR, Layout.Anchor.BOTTOM);
        move(VanillaHudElements.MOUNT_HEALTH, Layout.Anchor.BOTTOM);
        move(VanillaHudElements.INFO_BAR, Layout.Anchor.BOTTOM);
        move(VanillaHudElements.EXPERIENCE_LEVEL, Layout.Anchor.BOTTOM);
        move(VanillaHudElements.HELD_ITEM_TOOLTIP, Layout.Anchor.BOTTOM);
        move(VanillaHudElements.SPECTATOR_TOOLTIP, Layout.Anchor.BOTTOM);
        move(VanillaHudElements.OVERLAY_MESSAGE, Layout.Anchor.BOTTOM);
        move(VanillaHudElements.BOSS_BAR, Layout.Anchor.TOP);
        move(VanillaHudElements.PLAYER_LIST, Layout.Anchor.TOP);
        move(VanillaHudElements.STATUS_EFFECTS, Layout.Anchor.TOP_RIGHT);
        move(VanillaHudElements.SCOREBOARD, Layout.Anchor.RIGHT);
        move(VanillaHudElements.CHAT, Layout.Anchor.BOTTOM_LEFT);
        move(VanillaHudElements.SUBTITLES, Layout.Anchor.BOTTOM_RIGHT);

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, access) ->
                dispatcher.register(ClientCommandManager.literal("safearea").executes(context -> {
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

    private static void move(net.minecraft.resources.Identifier id, Layout.Anchor anchor) {
        HudElementRegistry.replaceElement(id, original -> (graphics, delta) -> {
            var pose = graphics.pose();
            pose.pushMatrix();
            pose.translate(SafeArea.dx(graphics.guiWidth(), anchor), SafeArea.dy(graphics.guiHeight(), anchor));
            try {
                original.render(graphics, delta);
            } finally {
                pose.popMatrix();
            }
        });
    }
}
