package org.example;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class ClockTimerActions {

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@content-desc=\"Timer\"]")
    private WebElement timerTabIcon;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"com.google.android.deskclock:id/timer_setup_digit_3\"]")
    private WebElement digitThree;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"com.google.android.deskclock:id/timer_setup_digit_1\"]")
    private WebElement digitOne;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_setup_time")
    private WebElement inputDisplay;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Start\"]")
    private WebElement startFloatingBtn;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_text")
    private WebElement activeCountdownLabel;

    public ClockTimerActions(AndroidDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void navigateToTimer() {
        timerTabIcon.click(); // סעיף 2 במטלה
    }

    public boolean isSetupScreenVisible() {
        return digitOne.isDisplayed(); // סעיף 1 במטלה
    }

    public void enterThirtyOneSeconds() {
        digitThree.click(); // סעיף 3 במטלה
        digitOne.click();
    }

    public String getCurrentInputValue() {
        return inputDisplay.getText(); // סעיף 4 במטלה
    }

    public void triggerStart() {
        startFloatingBtn.click(); // סעיף 5 במטלה
    }

    public String readRemainingTime() {
        return activeCountdownLabel.getText(); // סעיף 6 במטלה
    }
}