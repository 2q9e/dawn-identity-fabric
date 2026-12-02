package dev.codex.dawnidentity;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class DawnIdentityClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        IdentityConfig.load();

        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (!(screen instanceof MultiplayerScreen)) {
                return;
            }

            int buttonWidth = IdentityToggleLayout.buttonWidth(scaledWidth);
            int buttonHeight = IdentityToggleLayout.buttonHeight(scaledHeight);
            int x = IdentityToggleLayout.buttonX(scaledWidth, buttonWidth);
            int y = IdentityToggleLayout.buttonY(scaledHeight, buttonHeight);

            ButtonWidget toggle = ButtonWidget.builder(buttonText(client, buttonWidth), button -> {
                IdentityConfig.toggle();
                button.setMessage(buttonText(client, buttonWidth));
            }).dimensions(x, y, buttonWidth, buttonHeight).build();

            Screens.getButtons(screen).add(toggle);
        });
    }

    private static Text buttonText(MinecraftClient client, int buttonWidth) {
        boolean enabled = IdentityConfig.isEnabled();
        String state = enabled ? "ON" : "OFF";
        String fullLabel = "Dawn ID: " + state;
        String abbreviatedLabel = "Dawn: " + state;
        String label = IdentityToggleLayout.buttonLabel(enabled, buttonWidth,
                client.textRenderer.getWidth(Text.literal(fullLabel)),
                client.textRenderer.getWidth(Text.literal(abbreviatedLabel)));
        return Text.literal(label);
    }
}

