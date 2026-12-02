package dev.codex.dawnidentity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class IdentityToggleLayoutTest {
    @Test
    void keepsToggleWithinScreenAtStandardAndNarrowWidths() {
        int screenWidth = 100;

        int buttonWidth = IdentityToggleLayout.buttonWidth(screenWidth);
        int buttonX = IdentityToggleLayout.buttonX(screenWidth, buttonWidth);

        assertEquals(84, buttonWidth);
        assertEquals(8, buttonX);
        assertEquals("Dawn: ON", IdentityToggleLayout.buttonLabel(true, buttonWidth, 80, 48));

        int standardWidth = 250;
        int standardButtonWidth = IdentityToggleLayout.buttonWidth(standardWidth);
        int standardButtonX = IdentityToggleLayout.buttonX(standardWidth, standardButtonWidth);

        assertEquals(IdentityToggleLayout.BUTTON_WIDTH, standardButtonWidth);
        assertEquals(standardWidth - standardButtonWidth - IdentityToggleLayout.BUTTON_MARGIN, standardButtonX);
    }

    @Test
    void keepsToggleInsideEveryPositiveScreenWidth() {
        for (int screenWidth = 1; screenWidth <= 17; screenWidth++) {
            int buttonWidth = IdentityToggleLayout.buttonWidth(screenWidth);
            int buttonX = IdentityToggleLayout.buttonX(screenWidth, buttonWidth);

            assertTrue(buttonX >= 0);
            assertTrue(buttonX + buttonWidth <= screenWidth);
        }
    }

    @Test
    void keepsToggleInsideEveryPositiveScreenHeight() {
        for (int screenHeight = 1; screenHeight <= 26; screenHeight++) {
            int buttonHeight = IdentityToggleLayout.buttonHeight(screenHeight);
            int buttonY = IdentityToggleLayout.buttonY(screenHeight, buttonHeight);

            assertTrue(buttonY >= 0);
            assertTrue(buttonY + buttonHeight <= screenHeight);
        }
    }
}
