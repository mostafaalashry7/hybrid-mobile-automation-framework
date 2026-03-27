package tests.webTests;

import base.WebViewBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class cartTests extends WebViewBaseTest {

    @Test
    public void AddProductsToCart() {
        webLoginPage.login();
        webProductsPage.addBoltTshirtToCart();
        webProductsPage.addFleeceJacketToCart();
        webProductsPage.addOnesieToCart();
        Assert.assertEquals(webBasePage.numberOfCartProducts(), "3");
    }

    @Test
    public void removeProductsFromCart() {
        webLoginPage.login();
        webProductsPage.addBoltTshirtToCart();
        webProductsPage.addFleeceJacketToCart();
        webProductsPage.addOnesieToCart();
        webBasePage.goToCart();
        webCartPage.DeleteFleeceJacket();
        Assert.assertEquals(webBasePage.numberOfCartProducts(), "2");
    }


}
