package webViewPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class checkoutOverViewPage extends basePage {
    public checkoutOverViewPage(WebDriver driver) {
        super(driver);
    }


    private final By CancelButton = By.xpath("//button[@id='cancel']");
    private final By finishButton = By.xpath("//button[@id='finish']");
    private final By orderFinishedSuccessfullyImg = By.xpath("//img[@alt='Pony Express']");

    private final By boltTshirtPrice = By.xpath(
            "//div[@data-test='inventory-item']" +
                    "[.//div[text()='Sauce Labs Bolt T-Shirt']]" +
                    "//div[@data-test='inventory-item-price']"
    );
    private final By onesiePrice = By.xpath(
            "//div[@data-test='inventory-item']" +
                    "[.//div[text()='Sauce Labs Onesie']]" +
                    "//div[@data-test='inventory-item-price']"
    );

    private final By totalItemsAmount = By.xpath("//div[@data-test='subtotal-label']");
    private final By taxAmount = By.xpath("//div[@data-test='tax-label']");
    private final By totalAmount = By.xpath("//div[@data-test='total-label']");

    public void cancelPurchase(){

        wA1.click(CancelButton,5);
    }

    public void finishPurchase(){
        wA1.click(finishButton,5);
        wA1.waitForVisibility(orderFinishedSuccessfullyImg,5);
    }

    public boolean orderFinishedSuccessfully(){
        return wA1.isElementDisplayed(orderFinishedSuccessfullyImg);
    }

    public double getBoltTshirtPrice(){

        return wA1.getDouble(boltTshirtPrice,5);
    }

    public double getOnesiePrice(){

        return wA1.getDouble(onesiePrice,5);
    }

    public double getActualTotalItemsAmount(){
        return wA1.getDouble(totalItemsAmount,5);
    }

    public double getTaxAmount(){
        return wA1.getDouble(taxAmount,5);
    }

    public double getActualTotalAmount(){
        return wA1.getDouble(totalAmount,5);
    }

    public double getExpectedTotalItemsAmount(){
        return cA1.sum(getBoltTshirtPrice(),getOnesiePrice());
    }

    public double getExpectedTotalAmount(){
        return cA1.sum(getActualTotalItemsAmount(),getTaxAmount());
    }

}
