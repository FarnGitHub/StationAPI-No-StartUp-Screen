package farn.no_startup_screen.mixin.reload_fix;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import farn.no_startup_screen.NoStartUpScreen;
import net.modificationstation.stationapi.api.client.event.resource.TexturePackLoadedEvent;
import net.modificationstation.stationapi.impl.client.resource.AssetsReloaderImpl;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(AssetsReloaderImpl.class)
public class AssetsReloadImplMixin {

    @WrapMethod(method = "reload")
    private static void noStartUpScreen_cancelReload(TexturePackLoadedEvent.After event, Operation<Void> original) {
        if(!NoStartUpScreen.CONFIG.fixStationApiReload) {
            original.call(event);
        }
    }
}
