package webViewPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.common.commonActions;
import utils.web.webActions;

public class basePage {

    protected WebDriver driver;
    protected webActions wA1;
    protected commonActions cA1;


    public basePage(WebDriver driver ) {
        this.driver = driver;
        this.wA1 = new webActions(driver);
        this.cA1 = new commonActions();
    }

    protected final By cartButton =By.xpath("//a[@class='shopping_cart_link']");
    protected final By cartQuantityNumber =By.xpath("//span[@data-test='shopping-cart-badge']");

    public void goToCart(){
        wA1.click(cartButton,5);
    }

    public boolean isCartButtonDisplayed(){
        return wA1.isElementDisplayed(cartButton);
    }

    public String numberOfCartProducts(){
        return wA1.getText(cartQuantityNumber,5);
    }

    public void waitForCartButtonVisibility(){
        wA1.waitForVisibility(cartButton,10);
    }


}
