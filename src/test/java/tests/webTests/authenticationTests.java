package tests.webTests;

import base.WebViewBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class authenticationTests extends WebViewBaseTest {

    @Test
    public void loginTest() {
        webLoginPage.login();
        Assert.assertTrue(webBasePage.isCartButtonDisplayed());
    }

    @Test
    public void invalidLogin() {
        webLoginPage.invalidLogin();
        Assert.assertTrue(webLoginPage.isErrorMessageDisplayed());
    }
}
