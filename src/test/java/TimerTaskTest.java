package org.example;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class TimerTaskTest {
    static UiAutomator2Options options;
    AndroidDriver driver;

    @BeforeAll
    public static void defineCapability() {
        options = new UiAutomator2Options();
        options.setDeviceName("emulator-5554");
        options.setAutomationName("UiAutomator2");
        options.setPlatformName("Android");
        options.setPlatformVersion("15");
        // הגדרות האפליקציה לפי סעיף 1 במטלה
        options.setAppPackage("com.google.android.deskclock");
        options.setAppActivity("com.android.deskclock.DeskClock");
        options.setNoReset(false);
        options.setNewCommandTimeout(Duration.ofSeconds(150));
    }

    @BeforeEach
    public void loadDriver() throws MalformedURLException {
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);
    }

    @AfterEach
    public void closeDriver() {
        if (driver != null) driver.quit();
    }

    @Test
    public void testTimerFlow() throws InterruptedException {
        ClockTimerActions timer = new ClockTimerActions(driver);

        // סעיף 2: מעבר ללשונית טיימר
        timer.navigateToTimer();

        // סעיף 1: וידוא שהדף עלה
        Assertions.assertTrue(timer.isSetupScreenVisible(), "מסך הגדרת הטיימר לא הופיע");

        // סעיף 3: הקלדת 31 שניות
        timer.enterThirtyOneSeconds();

        // סעיף 4: וידוא שהזמן הוזן כראוי
        Assertions.assertEquals("00h 00m 31s", timer.getCurrentInputValue(), "הזמן שהוזן אינו תקין");

        // סעיף 5: לחיצה על התחלה
        timer.triggerStart();

        // סעיף 6: המתנה של 30 שניות ואימות שהזמן שנותר הוא 1
        Thread.sleep(30000);
        Assertions.assertEquals("1", timer.readRemainingTime(), "הזמן שנותר אחרי 30 שניות אינו תואם");
    }
}