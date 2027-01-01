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
        int buttonWidth = Math.min(220, Math.max(120, (screenWidth - 116) / 2));
        int buttonHeight = 42;
        int horizontalGap = 12;
        int verticalGap = 11;
        int panelWidth = buttonWidth * 2 + horizontalGap + 36;
        int panelHeight = 174;
        int panelX = (screenWidth - panelWidth) / 2;
        int idealY = screenHeight / 2 - panelHeight / 2 + 34;
        int panelY = Math.max(20, Math.min(idealY, screenHeight - panelHeight - 20));

        int leftButtonX = panelX + 18;
        int rightButtonX = leftButtonX + buttonWidth + horizontalGap;
        int topButtonY = panelY + 20;
        int bottomButtonY = topButtonY + buttonHeight + verticalGap;
        int languageWidth = Math.min(198, buttonWidth + 4);
        int languageHeight = 32;
        int languageX = panelX + (panelWidth - languageWidth) / 2;
        int languageY = bottomButtonY + buttonHeight + 10;

        return new Layout(panelX, panelY, panelWidth, panelHeight, buttonWidth, buttonHeight,
                leftButtonX, rightButtonX, topButtonY, bottomButtonY,
                languageX, languageY, languageWidth, languageHeight);
    }

    public static void drawPanel(DrawContext context, Layout layout) {
        int x = layout.panelX(), y = layout.panelY(), width = layout.panelWidth(), height = layout.panelHeight();
        roundedRect(context, x - 4, y + 5, width + 8, height + 8, 20, 0x40000000);
        roundedRect(context, x, y, width, height, 18, 0x64101C2B);
        roundedRect(context, x + 1, y + 1, width - 2, height - 2, 17, 0x1B9DB9D0);
        roundedRect(context, x + 2, y + 1, width - 4, 1, 1, 0x42FFFFFF);
    }

    public static void drawButton(DrawContext context, int x, int y, int width, int height,
                                  boolean hovered, boolean focused, boolean active) {
        int border = !active ? 0x556F8494 : hovered ? 0xD5DCEAF3 : 0x8298B3C5;
        int fill = !active ? 0x6C172331 : hovered ? 0xB52C4B62 : 0x9A172B3E;
        int inner = !active ? 0x183A4C5B : hovered ? 0x504E7894 : 0x3B39566D;

        roundedRect(context, x, y + 3, width, height, 11, 0x52000000);
        roundedRect(context, x, y, width, height, 11, border);
        roundedRect(context, x + 1, y + 1, width - 2, height - 2, 10, fill);
        roundedRect(context, x + 3, y + 3, width - 6, height - 6, 8, inner);
        roundedRect(context, x + 9, y + 3, width - 18, 1, 1, hovered ? 0x6AFFFFFF : 0x30FFFFFF);

        if (focused) {
            roundedRect(context, x - 2, y - 2, width + 4, height + 4, 13, 0xDCE6F1F8);
            roundedRect(context, x + 1, y + 1, width - 2, height - 2, 10, fill);
        }
    }

    private static void roundedRect(DrawContext context, int x, int y, int width, int height,
                                    int radius, int color) {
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
