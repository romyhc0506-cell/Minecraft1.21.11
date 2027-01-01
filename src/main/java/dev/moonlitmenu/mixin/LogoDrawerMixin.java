package dev.moonlitmenu.mixin;

import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.LogoDrawer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LogoDrawer.class)
public abstract class LogoDrawerMixin {
    @Inject(method = "draw(Lnet/minecraft/client/gui/DrawContext;IF)V",
            at = @At("HEAD"), cancellable = true)
    private void moonlitmenu$drawMinecraftLogoOnly(DrawContext context, int screenWidth,
                                                    float alpha, CallbackInfo ci) {
        int width = LogoDrawer.LOGO_REGION_WIDTH;
        int height = LogoDrawer.LOGO_REGION_HEIGHT;
        int x = (screenWidth - width) / 2;

        context.drawTexture(
                RenderPipelines.GUI_TEXTURED,
                LogoDrawer.LOGO_TEXTURE,
                x, LogoDrawer.LOGO_BASE_Y,
                0.0F, 0.0F,
                width, height,
                width, height,
                256, 64
        );
        ci.cancel();
    }
}
