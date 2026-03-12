package org.example;

public enum MenuConstants {
    NETWORK_INTERNET("Network & internet"),
    CONNECTED_DEVICES("Connected devices"),
    APP_LIST("Apps"),
    NOTIFS("Notifications"),
    POWER_BATTERY("Battery"),
    DISK_STORAGE("Storage"),
    SOUND_VIBRATION("Sound & vibration"),
    DISPLAY_TOUCH("Display & touch"),
    WALLPAPER_STYLE("Wallpaper & style"),
    ACCESSIBILITY_OPTS("Accessibility"),
    PRIVACY_SECURITY("Security & privacy"),
    MAPS_LOCATION("Location"),
    EMERGENCY_DATA("Safety & emergency"),
    ACCOUNT_PASSWORDS("Passwords, passkeys & accounts"),
    DIGITAL_WELLBEING("Digital Wellbeing & parental controls"),
    GOOGLE_SERVICES("Google"),
    SYSTEM_MENU("System"), // הערך שנדרש לסעיף 3
    EMULATED_INFO("About emulated device"), // הערך שנדרש לסעיף 4
    TIPS_SUPPORT("Tips & support");

    private final String label;


    MenuConstants(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}