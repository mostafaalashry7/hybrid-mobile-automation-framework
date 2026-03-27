package nativePages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class loginPage extends basePage {

    public loginPage(AndroidDriver driver) {
        super(driver);
    }

    private final By userIDField = AppiumBy.accessibilityId("test-Username");
    private final By passwordField = AppiumBy.accessibilityId("test-Password");
    private final By loginButton = AppiumBy.accessibilityId("test-LOGIN");
    private final By invalidLoginMSg = AppiumBy.xpath("//android.widget.TextView[@text=\"Username and password do not match any user in this service.\"]");

    private final String USERNAME = "standard_user";
    private final String PASSWORD = "secret_sauce";
    private final String invalidUserName = "wrong_user";

    public void login() {
mA1.sendKeys(userIDField, USERNAME);
mA1.sendKeys(passwordField,PASSWORD);
mA1.click(loginButton);
    }

    public void invalidLogin() {
        mA1.sendKeys(userIDField, invalidUserName);
        mA1.sendKeys(passwordField,PASSWORD);
        mA1.click(loginButton);
        mA1.waitForVisibility(invalidLoginMSg);
    }


    public boolean isErrorMessageDisplayed() {
       return mA1.isDisplayed(invalidLoginMSg);
    }

}