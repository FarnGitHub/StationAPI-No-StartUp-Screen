package farn.no_startup_screen.reload_fixer;

import net.fabricmc.loader.api.FabricLoader;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.mine_diver.unsafeevents.listener.ListenerPriority;
import net.minecraft.client.Minecraft;
import net.modificationstation.stationapi.api.StationAPI;
import net.modificationstation.stationapi.api.client.event.resource.AssetsReloadEvent;
import net.modificationstation.stationapi.api.client.event.resource.AssetsResourceReloaderRegisterEvent;
import net.modificationstation.stationapi.api.client.resource.ReloadScreenManager;
import net.modificationstation.stationapi.api.resource.ResourceManager;
import net.modificationstation.stationapi.api.resource.SynchronousResourceReloader;

public class ReloadFixer implements SynchronousResourceReloader {

    @EventListener(priority = ListenerPriority.LOWEST)
    public void register_textureManagerReload(AssetsResourceReloaderRegisterEvent event) {
        event.resourceManager.registerReloader(this);
    }

    public static boolean doStationApiReload() {
        if (!ReloadScreenManager.isReloadStarted()) {
            StationAPI.EVENT_BUS.post(AssetsReloadEvent.builder().build());
            return true;
        }
        return false;
    }

    @Override
    public void reload(ResourceManager manager) {
        //noinspection deprecation
        ((Minecraft) FabricLoader.getInstance().getGameInstance()).textureManager.reload();
    }
}
