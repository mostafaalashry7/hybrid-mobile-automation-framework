package base;

import org.testng.annotations.BeforeMethod;

public abstract class WebViewBaseTest extends BaseTest {
@BeforeMethod
    protected void openWebViewFlow() {

        loginPage.login();
        basePage.goToWebviewPage();
        webviewPage.navigateToSwagApp();
        webBasePage.waitForCartButtonVisibility();
        switchToWebView();

    }

    protected void backToNativeFromWebView() {
        switchToNativeApp();
    }
}