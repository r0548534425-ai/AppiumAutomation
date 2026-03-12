package org.example;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class SystemSettingsPage {
    // זיהוי הכותרת של דף ה-System
    @AndroidFindBy(xpath="//android.widget.FrameLayout[@content-desc=\"System\"]")
    private WebElement systemHeaderLabel;

    // זיהוי הכפתור והכותרת של דף ה-About [סעיפים 4-5]
    @AndroidFindBy(xpath="//android.widget.TextView[@text='About emulated device']")
    private WebElement deviceAboutEntry;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='About emulated device']")
    private WebElement deviceAboutHeader;

    private final AndroidDriver driver;

    public SystemSettingsPage(AndroidDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        this.driver = driver;
    }

    public void scrollToSystemOption() {
        // שימוש ב-MenuConstants המעודכן לגלילה [סעיף 3]
        String scrollCmd = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView("
                + "new UiSelector().text(\"" + MenuConstants.SYSTEM_MENU.getLabel() + "\"));";
        driver.findElement(AppiumBy.androidUIAutomator(scrollCmd)).click();
    }

    public boolean isSystemPageLoaded() {
        return systemHeaderLabel.isDisplayed();
    }

    public void enterDeviceAboutSection() {
        deviceAboutEntry.click();
    }

    public boolean isAboutPageVisible() {
        return deviceAboutHeader.isDisplayed();
    }
}