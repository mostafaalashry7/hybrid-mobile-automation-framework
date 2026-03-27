package nativePages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import utils.common.commonActions;
import utils.mobile.mobileActions;

public class basePage {

    protected AndroidDriver driver;
    protected mobileActions mA1;
    protected commonActions cA1;


    public basePage(AndroidDriver driver ) {
        this.driver = driver;
        this.mA1 = new mobileActions(driver);
        this.cA1 = new commonActions();
    }

    protected final By cartButton = AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"test-Cart\"]/android.view.ViewGroup/android.widget.ImageView");
    protected final By cartQuantityNumber =AppiumBy.xpath("//android.widget.TextView");
    protected final By sideBarButton = AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"test-Menu\"]/android.view.ViewGroup/android.widget.ImageView");
    protected final By webviewPageButton = AppiumBy.xpath("//android.widget.TextView[@text=\"WEBVIEW\"]");
    protected final By drawingPageButton = AppiumBy.xpath("//android.widget.TextView[@text=\"DRAWING\"]");

public void goToCart(){
    mA1.click(cartButton);
}
public void openSideBar(){
    mA1.click(sideBarButton);
}

public void goToWebviewPage(){
    openSideBar();
    mA1.click(webviewPageButton);
}

public void goToDrawingPage(){
    openSideBar();
    mA1.click(drawingPageButton);
}

public boolean isCartButtonDisplayed(){
    return mA1.isDisplayed(cartButton);
}

public String numberOfCartProducts(){
    return mA1.getText(cartQuantityNumber);
}


}
