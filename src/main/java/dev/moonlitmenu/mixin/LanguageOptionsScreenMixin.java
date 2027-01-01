package dev.moonlitmenu.mixin;

import dev.moonlitmenu.client.gui.GlassButton;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.option.GameOptionsScreen;
import net.minecraft.client.gui.screen.option.LanguageOptionsScreen;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.resource.language.LanguageManager;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LanguageOptionsScreen.class)
public abstract class LanguageOptionsScreenMixin extends GameOptionsScreen {
    protected LanguageOptionsScreenMixin(Screen parent, GameOptions options, LanguageManager languageManager) {
        super(parent, options, Text.translatable("options.language"));
    }

    @Inject(method = "initBody", at = @At("HEAD"), cancellable = true)
    private void moonlitmenu$showOnlySupportedLanguages(CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        int buttonWidth = Math.min(260, Math.max(150, width - 60));
        int buttonHeight = 40;
        int x = (width - buttonWidth) / 2;
        int firstY = Math.max(74, height / 2 - 48);

        GlassButton russian = addDrawableChild(new GlassButton(
                x, firstY, buttonWidth, buttonHeight,
                Text.literal("Русский"),
                button -> applyLanguage(client, "ru_ru")
        ));
        addDrawableChild(new GlassButton(
                x, firstY + 52, buttonWidth, buttonHeight,
                Text.literal("English"),
                button -> applyLanguage(client, "en_us")
        ));
        setInitialFocus(russian);
        ci.cancel();
    }

    private void applyLanguage(MinecraftClient client, String languageCode) {
        client.options.language = languageCode;
        client.options.write();
        client.reloadResources().thenRun(() -> client.execute(() ->
                ((LanguageOptionsScreen) (Object) this).close()
        ));
    }
}
