package farn.no_startup_screen.config;

public enum ReloadScreenType {
    DISABLE_ALL_THE_TIME("Disable All The Time"),
    ENABLED_ON_STARTUP_ONLY("Enabled On Startup Only"),
    DISABLE_ON_STARTUP_ONLY("Disable On Startup Only"),;

    public final String displayName;

    ReloadScreenType(String string) {
        this.displayName = string;
    }
}
