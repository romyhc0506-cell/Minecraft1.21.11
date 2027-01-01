package dev.moonlitmenu.client.gui;

import dev.moonlitmenu.client.MoonlitMenuClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

public final class AnimatedMenuBackground {
    private static final int FRAME_WIDTH = 414;
    private static final int FRAME_HEIGHT = 231;
    private static final long FRAME_DURATION_MS = 180L;
    private static final Identifier[] FRAMES = new Identifier[16];

    static {
        for (int i = 0; i < FRAMES.length; i++) {
            FRAMES[i] = Identifier.of(
                    MoonlitMenuClient.MOD_ID,
                    "textures/gui/background/frame_%02d.png".formatted(i)
            );
        }
    }

    private AnimatedMenuBackground() {}

    public static void render(DrawContext context, int screenWidth, int screenHeight) {
        int frame = (int) ((System.currentTimeMillis() / FRAME_DURATION_MS) % FRAMES.length);
        double scale = Math.max(screenWidth / (double) FRAME_WIDTH, screenHeight / (double) FRAME_HEIGHT);
        int drawWidth = (int) Math.ceil(FRAME_WIDTH * scale);
        int drawHeight = (int) Math.ceil(FRAME_HEIGHT * scale);
        int x = (screenWidth - drawWidth) / 2;
        int y = (screenHeight - drawHeight) / 2;

        context.drawTexture(
                RenderPipelines.GUI_TEXTURED,
                FRAMES[frame],
                x, y,
                0.0F, 0.0F,
                drawWidth, drawHeight,
                FRAME_WIDTH, FRAME_HEIGHT,
                FRAME_WIDTH, FRAME_HEIGHT
        );
        context.fill(0, 0, screenWidth, screenHeight, 0x30020A14);
    }
}
