package dev.safearea;

/** Pure math, no Minecraft types. */
public final class Layout {
    public enum Anchor {
        TOP(0, 1), BOTTOM(0, -1), RIGHT(-1, 0),
        TOP_RIGHT(-1, 1), BOTTOM_LEFT(1, -1), BOTTOM_RIGHT(-1, -1);

        final int x, y; // direction that points toward the screen centre
        Anchor(int x, int y) { this.x = x; this.y = y; }
    }

    private Layout() {}

    /** Margin on each side, in GUI pixels, for a safe area of the given percent. */
    public static int inset(int screen, int sizePercent) {
        return Math.round(screen * (100 - sizePercent) / 200f);
    }

    /** offsetPercent (-100..100) slides the safe area inside the margin, never off screen. */
    public static int move(int screen, int sizePercent, int offsetPercent, int direction) {
        int inset = inset(screen, sizePercent);
        return direction * inset + Math.round(inset * offsetPercent / 100f);
    }
}
