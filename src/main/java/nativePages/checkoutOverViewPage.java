package nativePages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class checkoutOverViewPage extends basePage {
    public checkoutOverViewPage(AndroidDriver driver) {
        super(driver);
    }


    private final By CancelButton = AppiumBy.accessibilityId("test-CANCEL");
    private final By finishButton = AppiumBy.accessibilityId("test-FINISH");
    private final By orderFinishedSuccessfullyImg = AppiumBy.xpath("//android.widget.ScrollView[@content-desc=\"test-CHECKOUT: COMPLETE!\"]/android.view.ViewGroup/android.widget.ImageView");


    private final By boltTshirtPrice =
            AppiumBy.xpath("//android.view.ViewGroup[@content-desc='test-Item']" +
                    "[.//android.widget.TextView[@text='Sauce Labs Bolt T-Shirt']]" +
                    "//android.view.ViewGroup[@content-desc='test-Price']/android.widget.TextView");
    private final By onesiePrice =
            AppiumBy.xpath("//android.view.ViewGroup[@content-desc='test-Item']" +
                    "[.//android.widget.TextView[@text='Sauce Labs Onesie']]" +
                    "//android.view.ViewGroup[@content-desc='test-Price']/android.widget.TextView");
    private final By totalItemsAmount = AppiumBy.xpath("//android.widget.TextView[contains(@text,'Item total')]");
    private final By taxAmount = AppiumBy.xpath("//android.widget.TextView[contains(@text,'Tax')]");
    private final By totalAmount = AppiumBy.xpath("//android.widget.TextView[starts-with(@text,'Total')]");

    public void cancelPurchase(){
        mA1.scrollUntilElementVisible(CancelButton,"down");
        mA1.click(CancelButton);
    }

    public void finishPurchase(){
        mA1.scrollUntilElementVisible(finishButton,"down");
        mA1.click(finishButton);
        mA1.waitForVisibility(orderFinishedSuccessfullyImg);
    }

    public boolean orderFinishedSuccessfully(){
        return mA1.isDisplayed(orderFinishedSuccessfullyImg);
    }


    public double getBoltTshirtPrice(){
        mA1.scrollUntilElementVisible(boltTshirtPrice,"down");
       return mA1.getDouble(boltTshirtPrice);
    }

    public double getOnesiePrice(){
        mA1.scrollUntilElementVisible(onesiePrice,"down");
        return mA1.getDouble(onesiePrice);
    }

    public double getActualTotalItemsAmount(){
        mA1.scrollUntilElementVisible(totalItemsAmount,"down");
        return mA1.getDouble(totalItemsAmount);
    }

    public double getTaxAmount(){
        mA1.scrollUntilElementVisible(taxAmount,"down");
        return mA1.getDouble(taxAmount);
    }

    public double getActualTotalAmount(){
        mA1.scrollUntilElementVisible(totalAmount,"down");
        return mA1.getDouble(totalAmount);
    }

   public double getExpectedTotalItemsAmount(){
       return cA1.sum(getBoltTshirtPrice(),getOnesiePrice());
   }

    public double getExpectedTotalAmount(){
        return cA1.sum(getActualTotalItemsAmount(),getTaxAmount());
    }



}
