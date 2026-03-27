package webViewPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class checkoutInformationPage extends basePage {
    public checkoutInformationPage(WebDriver driver) {
        super(driver);
    }

    private final String FirstName = "mostafa";
    private final String LastName = "alashry";
    private final int ZIPcode = 0;

    private final By firstNameField = By.xpath("//input[@id='first-name']");
    private final By lastNameField = By.xpath("//input[@id='last-name']");
    private final By ZIPField = By.xpath("//input[@id='postal-code']");
    private final By continueButton = By.xpath("//input[@id='continue']");

    public void fillInformations() {
        wA1.sendKeys(firstNameField, FirstName,5);
        wA1.sendKeys(lastNameField, LastName,5);
        wA1.sendNumbers(ZIPField, ZIPcode,5);
        wA1.click(continueButton,5);
    }
}