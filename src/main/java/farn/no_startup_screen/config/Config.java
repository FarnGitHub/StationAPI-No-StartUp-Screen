package farn.no_startup_screen.config;

import net.glasslauncher.mods.gcapi3.api.ConfigEntry;

public class Config {

    @ConfigEntry(name="Disable startup screen", description = "Disable loading screen that happen when launching the game")
    public Boolean disableStartupScreen = true;

    @ConfigEntry(name="Disable reload screen", description = "Disable loading screen that happen when switching texture pack and etc.")
    public Boolean disableReloadScreen = true;

    @ConfigEntry(name="Fix reloading order", description = "This fix the issue of having to reload twice when switching texture pack")
    public Boolean fixStationApiReload = true;
}
