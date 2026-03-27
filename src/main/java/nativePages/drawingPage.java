package nativePages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class drawingPage extends basePage {

    public drawingPage(AndroidDriver driver) {
        super(driver);
    }

         private final By drawingArea = AppiumBy.xpath("//android.widget.Image");

    public void drawStarAndTenOverTen() {


        mA1.drawBySize(drawingArea, 0.50, 0.08, 0.56, 0.22);
        mA1.drawBySize(drawingArea, 0.56, 0.22, 0.72, 0.22);
        mA1.drawBySize(drawingArea, 0.72, 0.22, 0.59, 0.31);
        mA1.drawBySize(drawingArea, 0.59, 0.31, 0.64, 0.46);
        mA1.drawBySize(drawingArea, 0.64, 0.46, 0.50, 0.37);
        mA1.drawBySize(drawingArea, 0.50, 0.37, 0.36, 0.46);
        mA1.drawBySize(drawingArea, 0.36, 0.46, 0.41, 0.31);
        mA1.drawBySize(drawingArea, 0.41, 0.31, 0.28, 0.22);
        mA1.drawBySize(drawingArea, 0.28, 0.22, 0.44, 0.22);
        mA1.drawBySize(drawingArea, 0.44, 0.22, 0.50, 0.08);


        mA1.drawBySize(drawingArea, 0.35, 0.52, 0.35, 0.66);


        mA1.drawBySize(drawingArea, 0.40, 0.52, 0.50, 0.52);
        mA1.drawBySize(drawingArea, 0.50, 0.52, 0.50, 0.66);
        mA1.drawBySize(drawingArea, 0.50, 0.66, 0.40, 0.66);
        mA1.drawBySize(drawingArea, 0.40, 0.66, 0.40, 0.52);


        mA1.drawBySize(drawingArea, 0.30, 0.71, 0.60, 0.71);


        mA1.drawBySize(drawingArea, 0.35, 0.76, 0.35, 0.90);


        mA1.drawBySize(drawingArea, 0.40, 0.76, 0.50, 0.76);
        mA1.drawBySize(drawingArea, 0.50, 0.76, 0.50, 0.90);
        mA1.drawBySize(drawingArea, 0.50, 0.90, 0.40, 0.90);
        mA1.drawBySize(drawingArea, 0.40, 0.90, 0.40, 0.76);
    }


}
