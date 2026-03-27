package base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import nativePages.basePage;
import nativePages.cartPage;
import nativePages.checkoutInformationPage;
import nativePages.checkoutOverViewPage;
import nativePages.drawingPage;
import nativePages.loginPage;
import nativePages.productsPage;
import nativePages.webviewPage;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.common.commonActions;
import utils.mobile.mobileActions;
import utils.web.webActions;
import java.net.URI;
import java.time.Duration;
import java.util.Set;

public abstract class BaseTest {

    protected AndroidDriver driver;
    protected AppiumDriverLocalService service;

    // utils
    protected mobileActions mobileActions;
    protected webActions webActions;
    protected commonActions commonActions;

    // native pages
    protected basePage basePage;
    protected cartPage cartPage;
    protected checkoutInformationPage checkoutInformationPage;
    protected checkoutOverViewPage checkoutOverViewPage;
    protected drawingPage drawingPage;
    protected loginPage loginPage;
    protected productsPage productsPage;
    protected webviewPage webviewPage;

    // webview pages
    protected webViewPages.basePage webBasePage;
    protected webViewPages.cartPage webCartPage;
    protected webViewPages.checkoutInformationPage webCheckoutInformationPage;
    protected webViewPages.checkoutOverViewPage webCheckoutOverViewPage;
    protected webViewPages.loginPage webLoginPage;
    protected webViewPages.productsPage webProductsPage;

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws Exception {
        service = new AppiumServiceBuilder()
                .usingPort(4723)
                .withArgument(() -> "--allow-insecure", "*:chromedriver_autodownload")
                .build();
        service.start();


        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setUdid("emulator-5554")
                .setAppPackage("com.swaglabsmobileapp")
                .setAppActivity("com.swaglabsmobileapp.MainActivity")
                .setNoReset(false);

        options.setCapability("chromedriverAutodownload",true);

        driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);

        initActions();
        initNativePages();
        initWebPages();
    }

    private void initActions() {
        mobileActions = new mobileActions(driver);
        webActions = new webActions(driver);
        commonActions = new commonActions();
    }

    private void initNativePages() {
        basePage = new basePage(driver);
        cartPage = new cartPage(driver);
        checkoutInformationPage = new checkoutInformationPage(driver);
        checkoutOverViewPage = new checkoutOverViewPage(driver);
        drawingPage = new drawingPage(driver);
        loginPage = new loginPage(driver);
        productsPage = new productsPage(driver);
        webviewPage = new webviewPage(driver);
    }

    private void initWebPages() {
        webBasePage = new webViewPages.basePage(driver);
        webCartPage = new webViewPages.cartPage(driver);
        webCheckoutInformationPage = new webViewPages.checkoutInformationPage(driver);
        webCheckoutOverViewPage = new webViewPages.checkoutOverViewPage(driver);
        webLoginPage = new webViewPages.loginPage(driver);
        webProductsPage = new webViewPages.productsPage(driver);
    }

    protected void switchToNativeApp() {
        driver.context("NATIVE_APP");
    }

    protected void switchToWebView() {
        long end = System.currentTimeMillis() + Duration.ofSeconds(15).toMillis();

        while (System.currentTimeMillis() < end) {
            Set<String> contexts = driver.getContextHandles();

            for (String context : contexts) {
                if (context.toLowerCase().contains("webview")) {
                    driver.context(context);
                    return;
                }
            }

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Interrupted while waiting for WEBVIEW context", e);
            }
        }

        throw new RuntimeException("WEBVIEW context was not found");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }

        if (service != null) {
            service.stop();
        }
    }
}