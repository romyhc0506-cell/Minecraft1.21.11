package dev.moonlitmenu.mixin;

import dev.moonlitmenu.client.gui.AnimatedMenuBackground;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public abstract class ScreenBackgroundMixin {
    @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true)
    private void moonlitmenu$replaceMenuBackground(DrawContext context, int mouseX, int mouseY,
                                                    float deltaTicks, CallbackInfo ci) {
        if (MinecraftClient.getInstance().world != null) return;

        AnimatedMenuBackground.render(context, context.getScaledWindowWidth(), context.getScaledWindowHeight());
        ci.cancel();
    }
}
