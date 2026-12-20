package farn.no_startup_screen.mixin.reload_on_escape;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.glasslauncher.mods.gcapi3.impl.screen.ScreenBuilder;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(ScreenBuilder.class)
public class GlassConfigScreenMixin extends Screen {

    @Shadow
    public void saveToEntries() {
        throw new AssertionError();
    }

    @WrapWithCondition(method="buttonClicked", at = @At(value = "INVOKE", target = "Lnet/glasslauncher/mods/gcapi3/impl/screen/ScreenBuilder;saveToEntries()V"))
    public boolean noStartUpScreen_moveReloadCall(ScreenBuilder instance) {
        return false;
    }

    @Override
    public void removed() {
        this.saveToEntries();
        super.removed();
    }
}
