package net.vanillaswitcher.mixin;

import net.minecraft.client.renderer.WeatherEffectRenderer;
import net.vanillaswitcher.VanillaSwitcherClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WeatherEffectRenderer.class)
public class MixinWeatherEffectRenderer {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void vs$hideWeather(CallbackInfo ci) {
        if (VanillaSwitcherClient.shouldHideWeather()) {
            ci.cancel();
        }
    }
}
