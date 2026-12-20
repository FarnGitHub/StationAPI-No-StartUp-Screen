package farn.no_startup_screen.mixin.reload_fix;

import farn.no_startup_screen.reload_fixer.ReloadFixer;
import net.minecraft.client.texture.TextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = TextureManager.class, priority = 999999)
public class TextureManagerMixin {

    @Inject(method="reload", at = @At("HEAD"), cancellable = true)
    public void noStartUpScreen_fixReload(CallbackInfo ci) {
        if(ReloadFixer.doStationApiReload()) {
            ci.cancel();
        }
    }

}
