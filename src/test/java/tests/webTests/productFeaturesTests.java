package tests.webTests;

import base.WebViewBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class productFeaturesTests extends WebViewBaseTest {

    @Test
    public void sortProductsLowToHigh() {
        webLoginPage.login();
        webProductsPage.sortLowToHigh();
        List<Double> prices = webProductsPage.getFirstProductsPrices(5);

        System.out.println(prices);
        Assert.assertTrue( webProductsPage.SortedLowToHighSuccessfully(prices));
    }

    @Test
    public void sortProductsHighToLow() {
        webLoginPage.login();
        webProductsPage.sortHighToLow();
        List<Double> prices = webProductsPage.getFirstProductsPrices(5);
        Assert.assertTrue( webProductsPage.SortedHighToLowSuccessfully(prices));
    }


}
