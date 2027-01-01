package dev.moonlitmenu.mixin;

import dev.moonlitmenu.client.gui.AnimatedMenuBackground;
import dev.moonlitmenu.client.gui.GlassButton;
import dev.moonlitmenu.client.gui.GlassUi;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {
    protected TitleScreenMixin(Text title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void moonlitmenu$buildMenu(CallbackInfo ci) {
        clearChildren();
        MinecraftClient client = MinecraftClient.getInstance();
        Screen parent = (Screen) (Object) this;
        GlassUi.Layout layout = GlassUi.layout(width, height);

        GlassButton singleplayer = addDrawableChild(new GlassButton(
                layout.leftButtonX(), layout.topButtonY(), layout.buttonWidth(), layout.buttonHeight(),
                Text.translatable("moonlit.menu.singleplayer"),
                button -> client.setScreen(new SelectWorldScreen(parent))
        ));

        addDrawableChild(new GlassButton(
                layout.rightButtonX(), layout.topButtonY(), layout.buttonWidth(), layout.buttonHeight(),
                Text.translatable("moonlit.menu.multiplayer"),
                button -> client.setScreen(new MultiplayerScreen(parent))
        ));

        addDrawableChild(new GlassButton(
                layout.leftButtonX(), layout.bottomButtonY(), layout.buttonWidth(), layout.buttonHeight(),
                Text.translatable("moonlit.menu.settings"),
                button -> client.setScreen(new OptionsScreen(parent, client.options))
        ));

        addDrawableChild(new GlassButton(
                layout.rightButtonX(), layout.bottomButtonY(), layout.buttonWidth(), layout.buttonHeight(),
                Text.translatable("moonlit.menu.leave"),
                button -> client.scheduleStop()
        ));

        boolean russian = "ru_ru".equalsIgnoreCase(client.options.language);
        Text languageLabel = Text.translatable(russian ? "moonlit.menu.language_ru" : "moonlit.menu.language_en");
        addDrawableChild(new GlassButton(
                layout.languageX(), layout.languageY(), layout.languageWidth(), layout.languageHeight(),
                languageLabel,
                button -> {
                    client.options.language = russian ? "en_us" : "ru_ru";
                    client.options.write();
                    client.reloadResources().thenRun(() -> client.execute(() -> client.setScreen(new TitleScreen())));
                }
        ));

        setInitialFocus(singleplayer);
    }

    @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true)
    private void moonlitmenu$drawAnimatedBackground(DrawContext context, int mouseX, int mouseY,
                                                      float deltaTicks, CallbackInfo ci) {
        AnimatedMenuBackground.render(context, width, height);
        GlassUi.drawPanel(context, GlassUi.layout(width, height));
        ci.cancel();
    }
}
