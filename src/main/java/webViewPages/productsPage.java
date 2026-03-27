package webViewPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.web.webActions;

import java.util.List;

public class productsPage extends basePage {
    public productsPage(WebDriver driver) {
        super(driver);
    }
    private final By filterButton =By.xpath("//select[@class='product_sort_container']");

    private final By BoltTshirtAddButton = By.xpath("//button[@name='add-to-cart-sauce-labs-bolt-t-shirt']");

    private final By FleeceJacketaddButton =By.xpath("//button[@name='add-to-cart-sauce-labs-fleece-jacket']");

    private final By OnesieAddButton = By.xpath("//button[@name='add-to-cart-sauce-labs-onesie']");

    public double getProductPriceByIndex(int index) {
        By locator = By.xpath(
                "(//div[@data-test='inventory-item']//div[@data-test='inventory-item-price'])[" + index + "]"
        );
        return wA1.getDouble(locator,5);
    }

        public List<Double> getFirstProductsPrices ( int count){
            return wA1.getFirstProductsPrices(
                    count,
                    By.xpath("//div[@data-test='inventory-item']"),
                    By.xpath(".//div[@data-test='inventory-item-name']"),
                    By.xpath(".//div[@data-test='inventory-item-price']"),
                    10
            );
        }



    public void addBoltTshirtToCart(){
        wA1.click(BoltTshirtAddButton,5);
    }

    public void addFleeceJacketToCart(){
        wA1.click(FleeceJacketaddButton,5);
    }

    public void addOnesieToCart(){
        wA1.click(OnesieAddButton,5);
        }

         public void sortLowToHigh(){
        wA1.selectdropdownbycontain(filterButton,"(low to high)",5);
    }

    public void sortHighToLow(){
        wA1.selectdropdownbycontain(filterButton,"(high to low)",5);
    }

    public boolean SortedLowToHighSuccessfully(List<Double> prices) {
        return cA1.isSortedAscending(prices);
    }

    public boolean SortedHighToLowSuccessfully(List<Double> prices) {
        return cA1.isSortedDescending(prices);
    }


}

