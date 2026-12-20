package farn.no_startup_screen.config;

import net.glasslauncher.mods.gcapi3.api.ConfigEntry;

public class Config {

    @ConfigEntry(name="Disable Reload Screen on start up only")
    public Boolean disableOnlyOnStartUP = false;

    @ConfigEntry(name="vanilla reload after StationAPI finished it reload")
    public Boolean fixStationApiReload = true;
}
