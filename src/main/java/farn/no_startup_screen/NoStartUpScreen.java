package farn.no_startup_screen;

import farn.no_startup_screen.config.Config;
import farn.no_startup_screen.reload_fixer.ReloadFixer;
import net.glasslauncher.mods.gcapi3.api.ConfigRoot;
import net.mine_diver.unsafeevents.listener.Listener;
import net.mine_diver.unsafeevents.listener.ListenerPriority;
import net.modificationstation.stationapi.api.StationAPI;
import net.modificationstation.stationapi.api.client.event.resource.AssetsResourceReloaderRegisterEvent;
import net.modificationstation.stationapi.api.client.resource.ReloadScreenManager;
import net.modificationstation.stationapi.api.tick.TickScheduler;

import java.util.Optional;

public class NoStartUpScreen {
    @ConfigRoot(value = "no_reload_screen", visibleName = "No Reload Screen Config")
    public static Config CONFIG = new Config();

    public static Optional<Thread> doReload(Runnable onFinished) {
        Thread thread = new Thread(() -> {
            //noinspection StatementWithEmptyBody
            while(!ReloadScreenManager.isReloadComplete());
            TickScheduler.CLIENT_RENDER_START.immediate(onFinished);
        });
        thread.start();
        return Optional.of(thread);
    }

    static {
        StationAPI.EVENT_BUS.register(
            Listener.<AssetsResourceReloaderRegisterEvent>simple()
            .listener(event -> event.resourceManager.registerReloader(new ReloadFixer()))
            .priority(ListenerPriority.LOWEST.numPriority)
            .build()
        );
    }
}
