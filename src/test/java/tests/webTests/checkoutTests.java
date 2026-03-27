package tests.webTests;

import base.WebViewBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class checkoutTests extends WebViewBaseTest {

    @Test
    public void calculatePrices() {
        webLoginPage.login();
        webProductsPage.addBoltTshirtToCart();
        webProductsPage.addOnesieToCart();
        webBasePage.goToCart();
        webCartPage.checkout();
        webCheckoutInformationPage.fillInformations();

        Assert.assertEquals(webCheckoutOverViewPage.getExpectedTotalItemsAmount(),webCheckoutOverViewPage.getActualTotalItemsAmount());
        Assert.assertEquals(webCheckoutOverViewPage.getExpectedTotalAmount(),webCheckoutOverViewPage.getActualTotalAmount());
    }

    @Test
    public void validateCartItemsStillTheSameAfterCancel() {
        webLoginPage.login();
        webProductsPage.addBoltTshirtToCart();
        webProductsPage.addOnesieToCart();
        webBasePage.goToCart();
        webCartPage.checkout();
        webCheckoutInformationPage.fillInformations();
        webCheckoutOverViewPage.cancelPurchase();
        Assert.assertEquals(webBasePage.numberOfCartProducts(), "2");
    }

    @Test
    public void validateOrderPlacedSuccessfully() {
        webLoginPage.login();
        webProductsPage.addBoltTshirtToCart();
        webProductsPage.addOnesieToCart();
        webBasePage.goToCart();
        webCartPage.checkout();
        webCheckoutInformationPage.fillInformations();
        webCheckoutOverViewPage.finishPurchase();

        Assert.assertTrue(webCheckoutOverViewPage.orderFinishedSuccessfully());
    }

}
