package nativePages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class cartPage extends basePage {

    public cartPage(AndroidDriver driver) {
        super(driver);
    }

    private final By continueShoppingButton = AppiumBy.xpath("//android.widget.TextView[@text=\"CONTINUE SHOPPING\"]");
    private final By checkoutButton = AppiumBy.accessibilityId("test-CHECKOUT");
    private final By deleteButton = AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"test-Delete\"]/android.view.ViewGroup");
    private final By FleeceJacketArea = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"test-Item\"])"+"//android.widget.TextView[@text=\"Sauce Labs Fleece Jacket\"]");

public void swipeAndDeleteFleeceJacket(){
    mA1.scrollUntilElementVisible(FleeceJacketArea,"down");
    mA1.swipeLeft(FleeceJacketArea);
    mA1.click(deleteButton);
}

public void checkout(){
    mA1.scrollUntilElementVisible(checkoutButton,"down");
    mA1.click(checkoutButton);
}











}
