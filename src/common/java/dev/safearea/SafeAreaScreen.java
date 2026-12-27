package dev.safearea;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.function.IntConsumer;

public class SafeAreaScreen extends Screen {
    private final Screen parent;

    public SafeAreaScreen(Screen parent) {
        super(Component.literal("Screen Safe Area"));
        this.parent = parent;
    }

    @Override
    public void onClose() {
        Opener.show(Minecraft.getInstance(), parent);
    }

    @Override
    protected void init() {
        int x = width / 2 - 100;
        int y = height / 2 - 60;
        SafeArea.Settings s = SafeArea.settings;
        addRenderableWidget(new Slider(x, y, "Safe Area Width", SafeArea.MIN_SIZE, 100, s.width, v -> s.width = v));
        addRenderableWidget(new Slider(x, y + 24, "Safe Area Height", SafeArea.MIN_SIZE, 100, s.height, v -> s.height = v));
        addRenderableWidget(new Slider(x, y + 48, "Horizontal Offset", -100, 100, s.offsetX, v -> s.offsetX = v));
        addRenderableWidget(new Slider(x, y + 72, "Vertical Offset", -100, 100, s.offsetY, v -> s.offsetY = v));
        if (Opener.CHAT_TOGGLE) {
            addRenderableWidget(Button.builder(chatLabel(), b -> {
                SafeArea.settings.moveTypingChat = !SafeArea.settings.moveTypingChat;
                b.setMessage(chatLabel());
            }).bounds(x, y + 96, 200, 20).build());
        }
        addRenderableWidget(Button.builder(Component.literal("Reset"), b -> {
            SafeArea.settings = new SafeArea.Settings();
            rebuildWidgets();
        }).bounds(x, y + 124, 98, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Done"), b -> onClose())
                .bounds(x + 102, y + 124, 98, 20).build());
    }

    private static Component chatLabel() {
        return Component.literal("Move Chat While Typing: " + (SafeArea.settings.moveTypingChat ? "ON" : "OFF"));
    }

    @Override
    public void removed() {
        SafeArea.save();
    }

    private static final class Slider extends AbstractSliderButton {
        private final String label;
        private final int min, max;
        private final IntConsumer setter;

        Slider(int x, int y, String label, int min, int max, int current, IntConsumer setter) {
            super(x, y, 200, 20, Component.empty(), (current - min) / (double) (max - min));
            this.label = label;
            this.min = min;
            this.max = max;
            this.setter = setter;
            updateMessage();
        }

        private int current() {
            return min + (int) Math.round(value * (max - min));
        }

        @Override
        protected void updateMessage() {
            setMessage(Component.literal(label + ": " + current() + "%"));
        }

        @Override
        protected void applyValue() {
            setter.accept(current());
        }
    }
}
