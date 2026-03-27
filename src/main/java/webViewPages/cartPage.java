package webViewPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class cartPage extends basePage {

    public cartPage(WebDriver driver) {
        super(driver);
    }

    private final By continueShoppingButton = By.xpath("//button[@name='continue-shopping']");
    private final By checkoutButton = By.xpath("//button[@name='checkout']");
    private final By deleteFleeceJacketButton = By.xpath("//button[@id='remove-sauce-labs-fleece-jacket']");

    public void DeleteFleeceJacket() {
        wA1.click(deleteFleeceJacketButton,5);
    }

    public void checkout() {
        wA1.click(checkoutButton,5);
    }

    public void clickContinueShopping() {
        wA1.click(continueShoppingButton,5);
    }

}