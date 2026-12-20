package farn.no_startup_screen;

import farn.no_startup_screen.config.Config;
import farn.no_startup_screen.mixin.ReloadScreenManagerAccessor;
import net.fabricmc.loader.api.FabricLoader;
import net.glasslauncher.mods.gcapi3.api.ConfigRoot;
import net.minecraft.client.Minecraft;
import net.modificationstation.stationapi.api.client.resource.ReloadScreenManager;
import net.modificationstation.stationapi.api.tick.TickScheduler;

public class NoStartUpScreen {
    @ConfigRoot(value = "no_reload_screen", visibleName = "No Reload Screen Config")
    public static Config CONFIG = new Config();

    public static Thread runReloadThread() {
        Thread thread = new Thread(() -> {
            //noinspection StatementWithEmptyBody
            while(!ReloadScreenManager.isReloadComplete());
            TickScheduler.CLIENT_RENDER_START.distributed(ReloadScreenManagerAccessor::noStarUpScreen_onFinish);
        });
        thread.start();
        return thread;
    }
}
