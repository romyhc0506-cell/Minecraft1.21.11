package dev.moonlitmenu.client.gui;

import net.minecraft.client.gui.DrawContext;

public final class GlassUi {
    private GlassUi() {}

    public record Layout(
            int panelX, int panelY, int panelWidth, int panelHeight,
            int buttonWidth, int buttonHeight,
            int leftButtonX, int rightButtonX, int topButtonY, int bottomButtonY,
            int languageX, int languageY, int languageWidth, int languageHeight
    ) {}

    public static Layout layout(int screenWidth, int screenHeight) {
        int buttonWidth = Math.min(212, Math.max(110, (screenWidth - 114) / 2));
        int buttonHeight = 38;
        int horizontalGap = 10;
        int verticalGap = 9;
        int panelWidth = buttonWidth * 2 + horizontalGap + 36;
        int panelHeight = 159;
        int panelX = (screenWidth - panelWidth) / 2;
        int idealY = screenHeight / 2 - panelHeight / 2 + 25;
        int panelY = Math.max(18, Math.min(idealY, screenHeight - panelHeight - 18));

        int leftButtonX = panelX + 18;
        int rightButtonX = leftButtonX + buttonWidth + horizontalGap;
        int topButtonY = panelY + 18;
        int bottomButtonY = topButtonY + buttonHeight + verticalGap;
        int languageWidth = Math.min(212, buttonWidth + 18);
        int languageHeight = 28;
        int languageX = panelX + (panelWidth - languageWidth) / 2;
        int languageY = bottomButtonY + buttonHeight + 10;

        return new Layout(panelX, panelY, panelWidth, panelHeight, buttonWidth, buttonHeight,
                leftButtonX, rightButtonX, topButtonY, bottomButtonY,
                languageX, languageY, languageWidth, languageHeight);
    }

    public static void drawPanel(DrawContext context, Layout layout) {
        int x = layout.panelX(), y = layout.panelY(), width = layout.panelWidth(), height = layout.panelHeight();
        roundedRect(context, x - 3, y + 3, width + 6, height + 6, 18, 0x44000000);
        roundedRect(context, x, y, width, height, 16, 0x77202F43);
        roundedRect(context, x + 1, y + 1, width - 2, height - 2, 15, 0x302B4963);
        roundedRect(context, x + 1, y + 1, width - 2, 2, 1, 0x36FFFFFF);
        roundedRect(context, x + 2, y + height - 3, width - 4, 1, 1, 0x1DFFFFFF);
    }

    public static void drawButton(DrawContext context, int x, int y, int width, int height,
                                  boolean hovered, boolean focused, boolean active) {
        int base = !active ? 0x503B4B5B : hovered ? 0xA83B5872 : 0x7C14263A;
        int inner = !active ? 0x183A4C5B : hovered ? 0x4C8EB0CA : 0x2F54728A;
        roundedRect(context, x, y + 2, width, height, 9, 0x4A000000);
        roundedRect(context, x, y, width, height, 9, hovered ? 0xB8E9F6FF : 0x8ED7E8F7);
        roundedRect(context, x + 1, y + 1, width - 2, height - 2, 8, base);
        roundedRect(context, x + 2, y + 2, width - 4, height - 4, 7, inner);
        roundedRect(context, x + 7, y + 2, width - 14, 1, 1, hovered ? 0x55FFFFFF : 0x2EFFFFFF);
        if (focused) {
            roundedRect(context, x - 1, y - 1, width + 2, height + 2, 10, 0xDDF4FBFF);
            roundedRect(context, x + 1, y + 1, width - 2, height - 2, 8, base);
        }
    }

    private static void roundedRect(DrawContext context, int x, int y, int width, int height, int radius, int color) {
        if (width <= 0 || height <= 0) return;
        int r = Math.max(0, Math.min(radius, Math.min(width, height) / 2));
        for (int row = 0; row < height; row++) {
            double distance = 0.0;
            if (row < r) distance = r - row - 0.5;
            else if (row >= height - r) distance = row - (height - r) + 0.5;
            int inset = distance <= 0.0 ? 0
                    : (int) Math.ceil(r - Math.sqrt(Math.max(0.0, r * r - distance * distance)));
            context.fill(x + inset, y + row, x + width - inset, y + row + 1, color);
        }
    }
}
