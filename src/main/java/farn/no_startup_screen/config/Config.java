package farn.no_startup_screen.config;

import net.glasslauncher.mods.gcapi3.api.ConfigEntry;

public class Config {

    @ConfigEntry(name="Disable Type", description = "When to disabled reload screen")
    public ReloadScreenType reloadScreenType = ReloadScreenType.DISABLE_ALL_THE_TIME;

    @ConfigEntry(name="Fix reloading order", description = "Make vanilla reload after StationAPI finished it own reload")
    public Boolean fixStationApiReload = true;
}
