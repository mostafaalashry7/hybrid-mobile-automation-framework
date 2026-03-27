package nativePages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class webviewPage extends basePage {

    public webviewPage(AndroidDriver driver) {
       super(driver);
    }

    private final String swagAppUrl ="https://www.saucedemo.com";

    private final By searchUrlField = AppiumBy.accessibilityId("test-enter a https url here...");
    private final By searchButton = AppiumBy.accessibilityId("test-GO TO SITE");

public void navigateToSwagApp(){
    mA1.sendKeys(searchUrlField,swagAppUrl);
    mA1.click(searchButton);
}
}
