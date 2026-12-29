package dev.safearea;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.screens.Screen;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Settings, saved to config/safearea.json. */
public final class SafeArea {
    public static final int MIN_SIZE = 60;

    public static final class Settings {
        public int width = 90;
        public int height = 90;
        public int offsetX = 0;
        public int offsetY = 0;
        public boolean moveTypingChat = true;
    }

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("safearea.json");

    public static Settings settings = load();
    /** Set by the command, consumed on the next tick so closing chat does not close the screen. */
    public static boolean openRequested;
    /** The screen being laid out, for widgets that do not know which screen owns them. */
    public static Screen currentScreen;

    private SafeArea() {}

    public static int dx(int screenWidth, Layout.Anchor anchor) {
        return Layout.move(screenWidth, settings.width, settings.offsetX, anchor.x);
    }

    public static int dy(int screenHeight, Layout.Anchor anchor) {
        return Layout.move(screenHeight, settings.height, settings.offsetY, anchor.y);
    }

    private static Settings load() {
        try {
            if (Files.exists(FILE)) {
                Settings s = GSON.fromJson(Files.readString(FILE), Settings.class);
                if (s != null) {
                    s.width = clamp(s.width, MIN_SIZE, 100);
                    s.height = clamp(s.height, MIN_SIZE, 100);
                    s.offsetX = clamp(s.offsetX, -100, 100);
                    s.offsetY = clamp(s.offsetY, -100, 100);
                    return s;
                }
            }
        } catch (IOException | RuntimeException e) {
            System.err.println("[safearea] Could not read config, using defaults: " + e);
        }
        return new Settings();
    }

    public static void save() {
        try {
            Files.writeString(FILE, GSON.toJson(settings));
        } catch (IOException e) {
            System.err.println("[safearea] Could not save config: " + e);
        }
    }

    private static int clamp(int v, int min, int max) {
        return Math.max(min, Math.min(max, v));
    }
}
