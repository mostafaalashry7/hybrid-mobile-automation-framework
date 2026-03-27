package tests.nativeTests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class productFeaturesTests extends BaseTest {

    @Test
    public void sortProductsLowToHigh() {
        loginPage.login();
        productsPage.sortLowToHigh();
        List<Double> prices = productsPage.getFirstProductsPrices(5);
        System.out.println(prices);
        Assert.assertTrue( productsPage.SortedLowToHighSuccessfully(prices));
    }

    @Test
    public void sortProductsHighToLow() {
        loginPage.login();
        productsPage.sortHighToLow();
        List<Double> prices = productsPage.getFirstProductsPrices(5);
        System.out.println(prices);
        Assert.assertTrue( productsPage.SortedHighToLowSuccessfully(prices));
    }

}
