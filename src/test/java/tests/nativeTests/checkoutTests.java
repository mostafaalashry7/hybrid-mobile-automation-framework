package tests.nativeTests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class checkoutTests extends BaseTest {

    @Test
    public void calculatePrices() {

        loginPage.login();
        productsPage.dragBoltTshirtToCart();
        productsPage.dragOnesieToCart();
        basePage.goToCart();
        cartPage.checkout();
        checkoutInformationPage.fillInformations();

        Assert.assertEquals(checkoutOverViewPage.getExpectedTotalItemsAmount(),checkoutOverViewPage.getActualTotalItemsAmount());
        Assert.assertEquals(checkoutOverViewPage.getExpectedTotalAmount(),checkoutOverViewPage.getActualTotalAmount());
    }

    @Test
    public void validateCartItemsStillTheSameAfterCancel() {
        loginPage.login();
        productsPage.dragBoltTshirtToCart();
        productsPage.dragOnesieToCart();
        basePage.goToCart();
        cartPage.checkout();
        checkoutInformationPage.fillInformations();
        checkoutOverViewPage.cancelPurchase();

        Assert.assertEquals(basePage.numberOfCartProducts(), "2");
    }

    @Test
    public void validateOrderPlacedSuccessfully() {
        loginPage.login();
        productsPage.dragBoltTshirtToCart();
        productsPage.dragOnesieToCart();
        basePage.goToCart();
        cartPage.checkout();
        checkoutInformationPage.fillInformations();
        checkoutOverViewPage.finishPurchase();

        Assert.assertTrue(checkoutOverViewPage.orderFinishedSuccessfully());
    }
}
