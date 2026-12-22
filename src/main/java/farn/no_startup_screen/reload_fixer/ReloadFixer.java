package farn.no_startup_screen.reload_fixer;

import farn.no_startup_screen.NoStartUpScreen;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.modificationstation.stationapi.api.StationAPI;
import net.modificationstation.stationapi.api.client.event.resource.AssetsReloadEvent;
import net.modificationstation.stationapi.api.client.resource.ReloadScreenManager;
import net.modificationstation.stationapi.api.resource.ResourceManager;
import net.modificationstation.stationapi.api.resource.SynchronousResourceReloader;

public class ReloadFixer implements SynchronousResourceReloader {

    public static boolean doStationApiReload() {
        if (NoStartUpScreen.CONFIG.fixStationApiReload && !ReloadScreenManager.isReloadStarted()) {
            StationAPI.EVENT_BUS.post(AssetsReloadEvent.builder().build());
            return true;
        }
        return false;
    }

    @Override
    public void reload(ResourceManager manager) {
        if(NoStartUpScreen.CONFIG.fixStationApiReload) {
            //noinspection deprecation
            Minecraft mc = (Minecraft) FabricLoader.getInstance().getGameInstance();
            mc.textureManager.reload();
            if(mc.world != null) mc.worldRenderer.reload();
        }
    }
}
