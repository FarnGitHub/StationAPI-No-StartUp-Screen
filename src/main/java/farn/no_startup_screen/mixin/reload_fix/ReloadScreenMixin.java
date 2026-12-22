package farn.no_startup_screen.mixin.reload_fix;

import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(targets = "net.modificationstation.stationapi.api.client.resource.ReloadScreen")
public class ReloadScreenMixin extends Screen {

    @Override
    protected void keyPressed(char character, int keyCode) {
    }
}
