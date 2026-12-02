package dev.codex.dawnidentity;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.network.chat.Component;

public final class DawnIdentityClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        IdentityConfig.load();

        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (!(screen instanceof JoinMultiplayerScreen)) {
                return;
            }

            int buttonWidth = IdentityToggleLayout.buttonWidth(scaledWidth);
            int buttonHeight = IdentityToggleLayout.buttonHeight(scaledHeight);
            int x = IdentityToggleLayout.buttonX(scaledWidth, buttonWidth);
            int y = IdentityToggleLayout.buttonY(scaledHeight, buttonHeight);

            Button toggle = Button.builder(buttonText(client, buttonWidth), button -> {
                IdentityConfig.toggle();
                button.setMessage(buttonText(client, buttonWidth));
            }).bounds(x, y, buttonWidth, buttonHeight).build();

            Screens.getWidgets(screen).add(toggle);
        });
    }

    private static Component buttonText(Minecraft client, int buttonWidth) {
        boolean enabled = IdentityConfig.isEnabled();
        String state = enabled ? "ON" : "OFF";
        String fullLabel = "Dawn ID: " + state;
        String abbreviatedLabel = "Dawn: " + state;
        String label = IdentityToggleLayout.buttonLabel(enabled, buttonWidth,
                client.font.width(Component.literal(fullLabel)),
                client.font.width(Component.literal(abbreviatedLabel)));
        return Component.literal(label);
    }
}
