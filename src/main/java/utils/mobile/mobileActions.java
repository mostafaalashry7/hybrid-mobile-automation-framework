package utils.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.*;

public class mobileActions {

    protected AndroidDriver driver;
    protected WebDriverWait wait;

    public mobileActions(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public WebDriverWait getwait() {
        return wait;
    }

    public void click(By locator) {
        getwait().until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public void clickable(By locator) {
        getwait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void waitForVisibility(By locator) {
        getwait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void waitForInvisibility(By locator) {
        getwait().until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void sendKeys(By locator, String text) {
        WebElement element = getwait().until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
        element.clear();
        element.sendKeys(text);
    }

    public void sendNumbers(By locator, int number) {
        WebElement element = getwait().until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
        element.clear();
        element.sendKeys(String.valueOf(number));
    }

    public void pressEnter() {
        driver.pressKey(new KeyEvent(AndroidKey.ENTER));
    }

    public String getText(By locator) {
        WebElement element = getwait().until(ExpectedConditions.visibilityOfElementLocated(locator));
        String text = element.getText();
        return text == null ? "" : text.trim();
    }

    public int getInt(By locator) {
        String text = getText(locator);
        return Integer.parseInt(text);
    }

    public double getDouble(By locator) {
        String text = getText(locator).replaceAll("[^0-9.]", "").trim();

        if (text.isEmpty()) {
            throw new RuntimeException("No numeric value found for locator: " + locator);
        }

        return Double.parseDouble(text);
    }

    public List<Double> getFirstProductsPrices(int count) {
        List<Double> prices = new ArrayList<>();
        Set<String> seenProducts = new LinkedHashSet<>();

        By scrollViewLocator = AppiumBy.accessibilityId("test-PRODUCTS");
        By itemLocator = AppiumBy.xpath(
                "//android.widget.ScrollView[@content-desc='test-PRODUCTS']" +
                        "//android.view.ViewGroup[@content-desc='test-Item']"
        );

        int maxScrolls = 10;

        while (prices.size() < count && maxScrolls > 0) {

            List<WebElement> items = driver.findElements(itemLocator);

            for (WebElement item : items) {

                List<WebElement> titleElements = item.findElements(
                        AppiumBy.xpath(".//*[@content-desc='test-Item title']")
                );

                List<WebElement> priceElements = item.findElements(
                        AppiumBy.xpath(".//*[@content-desc='test-Price']")
                );

                // تجاهل أي card لسه ظاهر جزئيًا
                if (titleElements.isEmpty() || priceElements.isEmpty()) {
                    continue;
                }

                String productName = titleElements.get(0).getText().trim();
                String rawPrice = priceElements.get(0).getText().trim();

                if (productName.isEmpty() || rawPrice.isEmpty()) {
                    continue;
                }

                String uniqueKey = productName + "|" + rawPrice;

                if (!seenProducts.contains(uniqueKey)) {
                    seenProducts.add(uniqueKey);

                    String cleanPrice = rawPrice.replaceAll("[^0-9.]", "").trim();
                    prices.add(Double.parseDouble(cleanPrice));
                }

                if (prices.size() == count) {
                    return prices;
                }
            }

            scrollInsideElement(scrollViewLocator, "down", 0.55);
            maxScrolls--;
        }

        return prices;
    }

    public void waitForTextToChange(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        String initialText = element.getText();
        if (initialText == null) {
            initialText = "";
        }
        initialText = initialText.trim();

        String finalInitialText = initialText;
        wait.until(driver -> {
            WebElement currentElement = driver.findElement(locator);
            String currentText = currentElement.getText();

            if (currentText == null) {
                currentText = "";
            }
            currentText = currentText.trim();

            if (finalInitialText.isEmpty()) {
                return !currentText.isEmpty();
            }

            return !currentText.equals(finalInitialText);
        });
    }

    public boolean isDisplayed(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return element.isDisplayed();
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }

    public void longPress(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

        Map<String, Object> params = new HashMap<>();
        params.put("elementId", ((RemoteWebElement) element).getId());
        params.put("duration", 2000);

        driver.executeScript("mobile: longClickGesture", params);
    }

    public void dragAndDrop(By source, By target) {
        WebElement sourceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(source));
        WebElement targetElement = wait.until(ExpectedConditions.visibilityOfElementLocated(target));

        Point targetCenter = getElementCenter(targetElement);

        Map<String, Object> params = new HashMap<>();
        params.put("elementId", ((RemoteWebElement) sourceElement).getId());
        params.put("endX", targetCenter.getX());
        params.put("endY", targetCenter.getY());

        driver.executeScript("mobile: dragGesture", params);
    }

    public void selectByContain(By dropdown, String partialText) {
        click(dropdown);

        By option = AppiumBy.androidUIAutomator(
                "new UiSelector().textContains(\"" + partialText + "\")"
        );

        click(option);
    }

    public void scrollGesture(String direction) {
        Dimension size = driver.manage().window().getSize();

        Map<String, Object> params = new HashMap<>();
        params.put("left", (int) (size.width * 0.1));
        params.put("top", (int) (size.height * 0.2));
        params.put("width", (int) (size.width * 0.8));
        params.put("height", (int) (size.height * 0.6));
        params.put("direction", direction);
        params.put("percent", 0.8);

        driver.executeScript("mobile: scrollGesture", params);
    }

    public void scrollUntilElementVisible(By locator, String direction) {
        int maxScrolls = 8;

        for (int i = 0; i < maxScrolls; i++) {
            List<WebElement> elements = driver.findElements(locator);

            for (WebElement element : elements) {
                if (element.isDisplayed()) {
                    return;
                }
            }

            scrollGesture(direction);
        }

        throw new RuntimeException("Element not found after scrolling " + direction);
    }

    public void scrollUntilTextVisible(String text, String direction) {
        int maxScrolls = 8;

        By textLocator = AppiumBy.androidUIAutomator("new UiSelector().text(\"" + text + "\")");

        for (int i = 0; i < maxScrolls; i++) {
            List<WebElement> elements = driver.findElements(textLocator);

            for (WebElement element : elements) {
                if (element.isDisplayed()) {
                    return;
                }
            }

            scrollGesture(direction);
        }

        throw new RuntimeException("Text not found after scrolling " + direction);
    }

    public void scrollToText(String text) {
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().text(\"" + text + "\"));"
        ));
    }

    public void scrollInsideElement(By locator, String direction, double percent) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

        Map<String, Object> params = new HashMap<>();
        params.put("elementId", ((RemoteWebElement) element).getId());
        params.put("direction", direction);
        params.put("percent", percent);

        driver.executeScript("mobile: scrollGesture", params);
    }

    public void drawByPixels(int startX, int startY, int endX, int endY) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                startX,
                startY
        ));

        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(finger.createPointerMove(
                Duration.ofMillis(800),
                PointerInput.Origin.viewport(),
                endX,
                endY
        ));

        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(swipe));
    }

    public void drawBySize(By locator, double XstartPlace, double YstartPlace, double XendPlace, double YendPlace) {
        waitForVisibility(locator);

        WebElement canvas = driver.findElement(locator);
        Rectangle rect = canvas.getRect();

        int x = rect.getX();
        int y = rect.getY();
        int w = rect.getWidth();
        int h = rect.getHeight();

        int startX = x + (int) (w * XstartPlace);
        int startY = y + (int) (h * YstartPlace);
        int endX = x + (int) (w * XendPlace);
        int endY = y + (int) (h * YendPlace);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence sequence = new Sequence(finger, 1);

        sequence.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                startX,
                startY
        ));

        sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        sequence.addAction(finger.createPointerMove(
                Duration.ofMillis(500),
                PointerInput.Origin.viewport(),
                endX,
                endY
        ));

        sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(sequence));
    }

    public void swipeRight(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Rectangle rect = element.getRect();

        int startX = rect.getX() + (int) (rect.getWidth() * 0.1);
        int endX = rect.getX() + (int) (rect.getWidth() * 0.9);
        int y = rect.getY() + rect.getHeight() / 2;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                startX,
                y
        ));

        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(finger.createPointerMove(
                Duration.ofMillis(500),
                PointerInput.Origin.viewport(),
                endX,
                y
        ));

        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(swipe));
    }

    public void swipeLeft(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Rectangle rect = element.getRect();

        int startX = rect.getX() + (int) (rect.getWidth() * 0.9);
        int endX = rect.getX() + (int) (rect.getWidth() * 0.1);
        int y = rect.getY() + rect.getHeight() / 2;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                startX,
                y
        ));

        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(finger.createPointerMove(
                Duration.ofMillis(500),
                PointerInput.Origin.viewport(),
                endX,
                y
        ));

        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(swipe));
    }

    private Point getElementCenter(WebElement element) {
        Rectangle rect = element.getRect();
        int centerX = rect.getX() + rect.getWidth() / 2;
        int centerY = rect.getY() + rect.getHeight() / 2;
        return new Point(centerX, centerY);
    }
}