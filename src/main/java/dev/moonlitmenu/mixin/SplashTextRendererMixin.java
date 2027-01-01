package dev.moonlitmenu.mixin;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.SplashTextRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SplashTextRenderer.class)
public abstract class SplashTextRendererMixin {
    @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;ILnet/minecraft/client/font/TextRenderer;F)V",
            at = @At("HEAD"), cancellable = true)
    private void moonlitmenu$hideVanillaSplash(DrawContext context, int screenWidth,
                                               TextRenderer textRenderer, float alpha, CallbackInfo ci) {
        ci.cancel();
    }
}
