package nativePages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class checkoutInformationPage extends basePage {
public checkoutInformationPage(AndroidDriver driver) {
    super(driver);
}

    private final String FirstName = "mostafa";
    private final String LastName = "alashry";
    private final int ZIPcode = 0;

    private final By firstNameField = AppiumBy.accessibilityId("test-First Name");
    private final By lastNameField = AppiumBy.accessibilityId("test-Last Name");
    private final By ZIPField= AppiumBy.accessibilityId("test-Zip/Postal Code");
    private final By continueButton = AppiumBy.xpath("//android.widget.TextView[@text=\"CONTINUE\"]");

    public void fillInformations(){
        mA1.sendKeys(firstNameField,FirstName);
        mA1.sendKeys(lastNameField,LastName);
        mA1.sendNumbers(ZIPField,ZIPcode);
        mA1.pressEnter();
        mA1.scrollUntilElementVisible(continueButton,"down");
        mA1.click(continueButton);
    }






}
