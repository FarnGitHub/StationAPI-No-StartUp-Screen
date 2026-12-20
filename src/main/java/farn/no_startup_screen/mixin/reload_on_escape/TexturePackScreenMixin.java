package farn.no_startup_screen.mixin.reload_on_escape;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.pack.PackScreen;
import net.minecraft.client.texture.TextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(value = PackScreen.class, priority = 100)
public class TexturePackScreenMixin extends Screen {

    @WrapWithCondition(method="buttonClicked", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/texture/TextureManager;reload()V"))
    public boolean noStartUpScreen_moveReloadCall(TextureManager instance) {
        return false;
    }

    public void removed() {
        this.minecraft.textureManager.reload();
        super.removed();
    }
}
