package tests.nativeTests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class cartTests  extends BaseTest {

    @Test
    public void AddProductsToCart() {
        loginPage.login();
        productsPage.dragBoltTshirtToCart();
        productsPage.dragFleeceJacketToCart();
        productsPage.dragOnesieToCart();
        Assert.assertEquals(basePage.numberOfCartProducts(), "3");
    }

    @Test
    public void removeProductsFromCart() {
        loginPage.login();
        productsPage.dragBoltTshirtToCart();
        productsPage.dragFleeceJacketToCart();
        productsPage.dragOnesieToCart();
        basePage.goToCart();
        cartPage.swipeAndDeleteFleeceJacket();
        Assert.assertEquals(basePage.numberOfCartProducts(), "2");
    }

}
