package dev.moonlitmenu.client.gui;

import dev.moonlitmenu.client.MoonlitMenuClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

public final class AnimatedMenuBackground {
    private static final int TEXTURE_WIDTH = 1280;
    private static final int TEXTURE_HEIGHT = 720;
    private static final Identifier BACKGROUND = Identifier.of(
            MoonlitMenuClient.MOD_ID,
            "textures/gui/background/premium.jpg"
    );

    private AnimatedMenuBackground() {}

    public static void render(DrawContext context, int screenWidth, int screenHeight) {
        // A very slow, subtle camera drift keeps the scene alive without magnifying pixels.
        double phase = System.currentTimeMillis() * 0.000035;
        double motion = 1.012 + Math.sin(phase) * 0.006;
        double scale = Math.max(screenWidth / (double) TEXTURE_WIDTH,
                screenHeight / (double) TEXTURE_HEIGHT) * motion;
        int drawWidth = (int) Math.ceil(TEXTURE_WIDTH * scale);
        int drawHeight = (int) Math.ceil(TEXTURE_HEIGHT * scale);
        int driftX = (int) Math.round(Math.sin(phase * 0.7) * 2.0);
        int driftY = (int) Math.round(Math.cos(phase * 0.55) * 1.5);
        int x = (screenWidth - drawWidth) / 2 + driftX;
        int y = (screenHeight - drawHeight) / 2 + driftY;

        context.drawTexture(
                RenderPipelines.GUI_TEXTURED,
                BACKGROUND,
                x, y,
                0.0F, 0.0F,
                drawWidth, drawHeight,
                TEXTURE_WIDTH, TEXTURE_HEIGHT,
                TEXTURE_WIDTH, TEXTURE_HEIGHT
        );
        context.fill(0, 0, screenWidth, screenHeight, 0x17030A14);
    }
}
