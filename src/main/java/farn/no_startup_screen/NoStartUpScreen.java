package farn.no_startup_screen;

import farn.no_startup_screen.mixin.ReloadScreenManagerAccessor;
import net.modificationstation.stationapi.api.client.resource.ReloadScreenManager;
import net.modificationstation.stationapi.api.tick.TickScheduler;

public class NoStartUpScreen {
    public static Thread runReloadThread() {
        Thread thread = new Thread(() -> {
            //noinspection StatementWithEmptyBody
            while(!ReloadScreenManager.isReloadComplete());
            TickScheduler.CLIENT_RENDER_START.distributed(
                ReloadScreenManagerAccessor::noStarUpScreen_onFinish
            );
        });
        thread.start();
        return thread;
    }
}
