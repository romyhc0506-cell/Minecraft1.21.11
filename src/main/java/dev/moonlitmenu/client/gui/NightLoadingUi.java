package dev.moonlitmenu.client.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

public final class NightLoadingUi {
    private NightLoadingUi() {}

    public static void render(DrawContext context, float rawProgress, Text title) {
        int screenWidth = context.getScaledWindowWidth();
        int screenHeight = context.getScaledWindowHeight();

        // Leave the vanilla loading lifecycle untouched, but dim every vanilla pixel.
        context.fill(0, 0, screenWidth, screenHeight, 0xF3000000);

        int barWidth = Math.min(340, Math.max(176, screenWidth / 3));
        int barHeight = 5;
        int barX = (screenWidth - barWidth) / 2;
        int barY = Math.min(screenHeight - 52, Math.max(80, (int) (screenHeight * 0.675f)));

        context.drawCenteredTextWithShadow(
                MinecraftClient.getInstance().textRenderer,
                title,
                screenWidth / 2,
                barY - 30,
                0xFF879198
        );

        // Low-contrast graphite track with a muted slate fill. No flashing or bright white.
        context.fill(barX - 1, barY - 1, barX + barWidth + 1, barY + barHeight + 1, 0xFF252B31);
        context.fill(barX, barY, barX + barWidth, barY + barHeight, 0xFF11161B);

        float progress = Float.isFinite(rawProgress) ? Math.max(0.0f, Math.min(1.0f, rawProgress)) : 0.0f;
        int fillWidth = Math.round(barWidth * progress);
        if (fillWidth > 0) {
            context.fill(barX, barY, barX + fillWidth, barY + barHeight, 0xFF60727A);
        }

        String percent = Math.round(progress * 100.0f) + "%";
        context.drawCenteredTextWithShadow(
                MinecraftClient.getInstance().textRenderer,
                Text.literal(percent),
                screenWidth / 2,
                barY + 13,
                0xFF69757C
        );
    }
}
