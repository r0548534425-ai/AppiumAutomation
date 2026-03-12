package org.example;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class Task2 {
    static UiAutomator2Options deviceOptions;
    AndroidDriver driver;

    @BeforeAll
    public static void setupCapabilities() {
        deviceOptions = new UiAutomator2Options();
        deviceOptions.setDeviceName("emulator-5554");
        deviceOptions.setAutomationName("UiAutomator2");
        deviceOptions.setPlatformName("Android");
        deviceOptions.setPlatformVersion("15");
        // הגדרות ה-Package וה-Activity הנדרשות במטלה [סעיף 1]
        deviceOptions.setAppPackage("com.android.settings");
        deviceOptions.setAppActivity("com.android.settings.Settings");
        deviceOptions.setNoReset(false);
        deviceOptions.setNewCommandTimeout(Duration.ofSeconds(150));
    }

    @BeforeEach
    public void startDriver() throws MalformedURLException {
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), deviceOptions);
    }

    @AfterEach
    public void stopDriver() {
        if (driver != null) driver.quit();
    }

    @Test
    @DisplayName("בדיקת זרימת ניווט מלאה - הגדרות מערכת ואודות")
    public void verifySettingsNavigation() {
        SystemSettingsPage settingsScreen = new SystemSettingsPage(driver);

        // שלב 3: גלילה ל-System ולחיצה
        settingsScreen.scrollToSystemOption();
        Assertions.assertTrue(settingsScreen.isSystemPageLoaded(), "דף המערכת לא עלה בהצלחה");

        // שלב 4: לחיצה על About emulated device
        settingsScreen.enterDeviceAboutSection();

        // שלב 5: וידוא שדף האודות עלה
        Assertions.assertTrue(settingsScreen.isAboutPageVisible(), "דף 'אודות המכשיר' לא הוצג");
    }
}