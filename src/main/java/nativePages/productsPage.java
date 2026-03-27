package nativePages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

import java.util.List;

public class productsPage extends basePage {
    public productsPage(AndroidDriver driver) {
        super(driver);
    }
    private final By filterButton = AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"test-Modal Selector Button\"]/android.view.ViewGroup/android.view.ViewGroup/android.widget.ImageView");
    private final By filterLowToHighButton = AppiumBy.xpath("//android.widget.TextView[@text=\"Price (low to high)\"]");
    private final By changeViewProducts = AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"test-Toggle\"]/android.widget.ImageView");

    private final By BoltTshirtDragButton = AppiumBy.xpath(
            "//android.view.ViewGroup[@content-desc='test-Item']" +
                    "[.//android.widget.TextView[@text='Sauce Labs Bolt T-Shirt']]" +
                    "//android.view.ViewGroup[@content-desc='test-Drag Handle']");

    private final By FleeceJacketDragButton = AppiumBy.xpath(
            "//android.view.ViewGroup[@content-desc='test-Item']" +
                    "[.//android.widget.TextView[@text='Sauce Labs Fleece Jacket']]" +
                    "//android.view.ViewGroup[@content-desc='test-Drag Handle']");

    private final By OnesieDragButton = AppiumBy.xpath(
            "//android.view.ViewGroup[@content-desc='test-Item']" +
                    "[.//android.widget.TextView[@text='Sauce Labs Onesie']]" +
                    "//android.view.ViewGroup[@content-desc='test-Drag Handle']");

    private final By dropToCartField = AppiumBy.accessibilityId("test-Cart drop zone");

    public double getProductPriceByIndex(int index) {
        By locator = AppiumBy.xpath(
                "(//android.view.ViewGroup[@content-desc='test-Item']" +
                        "//android.view.ViewGroup[@content-desc='test-Price']" +
                        "/android.widget.TextView)[" + index + "]"
        );


        return mA1.getDouble(locator);
    }

    public List<Double> getFirstProductsPrices(int count) {
        return mA1.getFirstProductsPrices(count);
    }

    public void dragBoltTshirtToCart(){
        mA1.scrollUntilElementVisible(BoltTshirtDragButton,"down");
        mA1.dragAndDrop(BoltTshirtDragButton, dropToCartField);
    }

    public void dragFleeceJacketToCart(){
        mA1.scrollUntilElementVisible(FleeceJacketDragButton,"down");
        mA1.dragAndDrop(FleeceJacketDragButton, dropToCartField);
    }

    public void dragOnesieToCart(){
        mA1.scrollUntilElementVisible(OnesieDragButton,"down");
        mA1.dragAndDrop(OnesieDragButton, dropToCartField);
    }

    public void sortLowToHigh(){
        mA1.selectByContain(filterButton,"(low to high)");
    }

    public void sortHighToLow(){
        mA1.selectByContain(filterButton,"(high to low)");
    }

    public boolean SortedLowToHighSuccessfully(List<Double> prices) {
        return cA1.isSortedAscending(prices);
    }

    public boolean SortedHighToLowSuccessfully(List<Double> prices) {
        return cA1.isSortedDescending(prices);
    }



}
