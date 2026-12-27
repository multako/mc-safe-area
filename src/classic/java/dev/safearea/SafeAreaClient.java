package dev.safearea;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class SafeAreaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        TitleMenu.register();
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
}
