package dev.codex.dawnidentity;

/** Keeps the multiplayer toggle inside the available screen area. */
public final class IdentityToggleLayout {
    public static final int BUTTON_WIDTH = 112;
    public static final int BUTTON_HEIGHT = 20;
    public static final int BUTTON_MARGIN = 8;
    public static final int BUTTON_TOP = 0;

    private IdentityToggleLayout() {
    }

    public static int buttonWidth(int screenWidth) {
        int availableWidth = screenWidth - BUTTON_MARGIN * 2;
        return Math.min(BUTTON_WIDTH, Math.max(1, availableWidth));
    }

    public static int buttonX(int screenWidth, int buttonWidth) {
        int visibleButtonWidth = Math.max(1, buttonWidth);
        return Math.max(0, Math.min(screenWidth - visibleButtonWidth,
                screenWidth - visibleButtonWidth - BUTTON_MARGIN));
    }

    public static int buttonHeight(int screenHeight) {
        return Math.max(1, Math.min(BUTTON_HEIGHT, screenHeight));
    }

    public static int buttonY(int screenHeight, int buttonHeight) {
        return Math.max(0, Math.min(BUTTON_TOP, screenHeight - buttonHeight));
    }

    public static String buttonLabel(boolean enabled, int buttonWidth, int fullLabelWidth,
                                     int abbreviatedLabelWidth) {
        String state = enabled ? "ON" : "OFF";
        int availableTextWidth = Math.max(0, buttonWidth - BUTTON_MARGIN);

        if (fullLabelWidth <= availableTextWidth) {
            return "Dawn ID: " + state;
        }
        if (abbreviatedLabelWidth <= availableTextWidth) {
            return "Dawn: " + state;
        }
        return state;
    }
}
