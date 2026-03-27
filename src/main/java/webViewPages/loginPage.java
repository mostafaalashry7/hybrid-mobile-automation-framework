package webViewPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class loginPage extends basePage {

    public loginPage(WebDriver driver) {
        super(driver);
    }

    private final By userIDField = By.xpath("//input[@id='user-name']");
    private final By passwordField = By.xpath("//input[@id='password']");
    private final By loginButton = By.xpath("//input[@id='login-button']");
    private final By invalidLoginMSg = By.xpath("//h3[@data-test='error']");

    private final String USERNAME = "standard_user";
    private final String PASSWORD = "secret_sauce";
    private final String invalidUserName = "wrong_user";

    public void login() {
        wA1.sendKeys(userIDField, USERNAME,5);
        wA1.sendKeys(passwordField, PASSWORD,5);
        wA1.click(loginButton,5);
    }

    public void invalidLogin() {
        wA1.sendKeys(userIDField, invalidUserName,5);
        wA1.sendKeys(passwordField, PASSWORD,5);
        wA1.click(loginButton,5);
        wA1.waitForVisibility(invalidLoginMSg,5);
    }


    public boolean isErrorMessageDisplayed() {
        return wA1.isElementDisplayed(invalidLoginMSg);
    }
}

