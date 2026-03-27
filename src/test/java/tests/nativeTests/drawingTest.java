package tests.nativeTests;

import base.BaseTest;
import org.testng.annotations.Test;

public class drawingTest extends BaseTest {

    @Test
    public void drawingStarAndTenOverTen() throws InterruptedException {
        loginPage.login();
        basePage.goToDrawingPage();
        drawingPage.drawStarAndTenOverTen();
    }

}
