package dev.moonlitmenu.mixin;

import dev.moonlitmenu.client.gui.NightLoadingUi;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.world.LevelLoadingScreen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelLoadingScreen.class)
public abstract class LevelLoadingScreenMixin {
    @Shadow
    private float loadProgress;

    @Inject(method = "render", at = @At("TAIL"))
    private void moonlitmenu$darkenWorldLoading(DrawContext context, int mouseX, int mouseY,
                                                float deltaTicks, CallbackInfo ci) {
        NightLoadingUi.render(context, loadProgress, Text.translatable("moonlit.loading.world"));
    }
}
