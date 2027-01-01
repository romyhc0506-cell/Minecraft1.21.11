package dev.moonlitmenu.client.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;

public final class GlassButton extends ButtonWidget.Text {
    public GlassButton(int x, int y, int width, int height,
                       net.minecraft.text.Text message, ButtonWidget.PressAction onPress) {
        super(x, y, width, height, message, onPress, DEFAULT_NARRATION_SUPPLIER);
    }

    @Override
    protected void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        GlassUi.drawButton(context, getX(), getY(), getWidth(), getHeight(),
                isHovered(), isFocused(), active);

        int textColor = active ? 0xFFF4F8FC : 0xFF9EADBA;
        context.drawCenteredTextWithShadow(
                MinecraftClient.getInstance().textRenderer,
                getMessage(),
                getX() + getWidth() / 2,
                getY() + (getHeight() - 9) / 2,
                textColor
        );
    }
}
