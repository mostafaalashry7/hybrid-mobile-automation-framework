package tests.nativeTests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class authenticationTests extends BaseTest {

    @Test
    public void login() {
        loginPage.login();
        Assert.assertTrue(basePage.isCartButtonDisplayed());
    }

    @Test
    public void invalidLogin() {
        loginPage.invalidLogin();
        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
    }
}
