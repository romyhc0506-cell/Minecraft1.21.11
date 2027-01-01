package dev.moonlitmenu.client.gui;

import dev.moonlitmenu.client.MoonlitMenuClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

public final class AnimatedMenuBackground {
    private static final int TEXTURE_WIDTH = 1920;
    private static final int TEXTURE_HEIGHT = 1080;
    private static final long FRAME_DURATION_MS = 145L;
    private static final Identifier[] FRAMES = new Identifier[16];

    static {
        for (int i = 0; i < FRAMES.length; i++) {
            FRAMES[i] = Identifier.of(
                    MoonlitMenuClient.MOD_ID,
                    "textures/gui/background/frame_%02d.jpg".formatted(i)
            );
        }
    }

    private AnimatedMenuBackground() {}

    public static void render(DrawContext context, int screenWidth, int screenHeight) {
        long now = System.currentTimeMillis();
        int frame = (int) ((now / FRAME_DURATION_MS) % FRAMES.length);
        double phase = now * 0.000018;
        double scale = Math.max(screenWidth / (double) TEXTURE_WIDTH,
                screenHeight / (double) TEXTURE_HEIGHT) * (1.006 + Math.sin(phase) * 0.004);
        int drawWidth = (int) Math.ceil(TEXTURE_WIDTH * scale);
        int drawHeight = (int) Math.ceil(TEXTURE_HEIGHT * scale);
        int driftX = (int) Math.round(Math.sin(phase * 0.7) * 2.0);
        int driftY = (int) Math.round(Math.cos(phase * 0.55) * 1.5);
        int x = (screenWidth - drawWidth) / 2 + driftX;
        int y = (screenHeight - drawHeight) / 2 + driftY;

        context.drawTexture(
                RenderPipelines.GUI_TEXTURED,
                FRAMES[frame],
                x, y,
                0.0F, 0.0F,
                drawWidth, drawHeight,
                TEXTURE_WIDTH, TEXTURE_HEIGHT,
                TEXTURE_WIDTH, TEXTURE_HEIGHT
        );
        context.fill(0, 0, screenWidth, screenHeight, 0x12030A14);
    }
}
