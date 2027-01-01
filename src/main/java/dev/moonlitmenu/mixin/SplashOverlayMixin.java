package dev.moonlitmenu.mixin;

import dev.moonlitmenu.client.gui.NightLoadingUi;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.SplashOverlay;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SplashOverlay.class)
public abstract class SplashOverlayMixin {
    @Shadow
    private float progress;

    @Inject(method = "render", at = @At("TAIL"))
    private void moonlitmenu$darkenStartupLoading(DrawContext context, int mouseX, int mouseY,
                                                  float deltaTicks, CallbackInfo ci) {
        NightLoadingUi.render(context, progress, Text.translatable("moonlit.loading.startup"));
    }
}
