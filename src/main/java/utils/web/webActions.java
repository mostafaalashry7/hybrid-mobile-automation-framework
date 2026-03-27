package utils.web;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class webActions {

    protected WebDriver driver;
    protected Actions actions;
    protected static final int DEFAULT_WAIT = 10;

    public webActions(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
    }

    public WebDriver getBrowser() {
        return driver;
    }

    public Actions getActions() {
        return actions;
    }

    public WebDriverWait getwait(int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    public void navigate(String url) {
        driver.get(url);
    }

    public void navigateBack() {
        driver.navigate().back();
    }

    public void navigateForward() {
        driver.navigate().forward();
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentURL() {
        return driver.getCurrentUrl();
    }

    public void implicitWait(int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }

    public void waitForUrlToContain(String fraction, int time) {
        getwait(time).until(ExpectedConditions.urlContains(fraction));
    }

    public void waitForUrlToChange(int seconds) {
        String currentUrl = driver.getCurrentUrl();
        getwait(seconds).until(ExpectedConditions.not(ExpectedConditions.urlToBe(currentUrl)));
    }

    public boolean waitForVisibility(By locator, int timeoutSeconds) {
        try {
            getwait(timeoutSeconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void waitForInvisibility(By locator, int timeoutSeconds) {
        getwait(timeoutSeconds).until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void clickable(By locator, int timeoutSeconds) {
        getwait(timeoutSeconds).until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void fluentWait(By locator, int timeoutSeconds, int pollingMillis, String timeoutMessage) {
        Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeoutSeconds))
                .pollingEvery(Duration.ofMillis(pollingMillis))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .withMessage(timeoutMessage);

        fluentWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public boolean isElementDisplayed(By locator) {
        try {
            List<WebElement> elements = driver.findElements(locator);
            return !elements.isEmpty() && elements.get(0).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getText(By locator, int seconds) {
        scrollToCenter(locator, seconds);
        WebElement field = getwait(seconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
        return field.getText().trim();
    }

    public int getInt(By locator, int time) {
        String text = getText(locator, time).trim();
        return Integer.parseInt(text);
    }

    public double getDouble(By locator, int seconds) {
        scrollToCenter(locator, seconds);
        String text = getText(locator, seconds).replaceAll("[^0-9.]", "").trim();

        if (text.isEmpty()) {
            throw new RuntimeException("No numeric value found for locator: " + locator);
        }

        return Double.parseDouble(text);
    }

    public List<Double> getFirstProductsPrices(int count, By itemLocator, By nameLocator, By priceLocator, int seconds) {
        List<Double> prices = new ArrayList<>();
        Set<String> seenProducts = new HashSet<>();
        int maxScrolls = 10;

        while (prices.size() < count && maxScrolls > 0) {

            List<WebElement> items = driver.findElements(itemLocator);

            for (WebElement item : items) {
                String productName = item.findElement(nameLocator).getText().trim();
                String rawPrice = item.findElement(priceLocator).getText().trim();

                String uniqueKey = productName + "|" + rawPrice;

                if (!seenProducts.contains(uniqueKey)) {
                    seenProducts.add(uniqueKey);

                    String cleanPrice = rawPrice.replaceAll("[^0-9.]", "");
                    prices.add(Double.parseDouble(cleanPrice));
                }

                if (prices.size() == count) {
                    return prices;
                }
            }

            ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 600);");
            maxScrolls--;
        }

        return prices;
    }

    public String getValue(By locator, int seconds) {
        WebElement field = getwait(seconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
        return field.getAttribute("value");
    }

    public void scrollToCenter(By locator, int seconds) {
        WebElement element = getwait(seconds).until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});",
                element
        );
    }

    public void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
    }

    public void scrollToElement(By locator, int seconds) {
        for (int i = 0; i < 2; i++) {
            try {
                WebElement element = getwait(seconds)
                        .until(ExpectedConditions.presenceOfElementLocated(locator));

                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});",
                        element
                );

                getwait(seconds).until(ExpectedConditions.visibilityOf(element));
                return;

            } catch (StaleElementReferenceException e) {
                // retry
            }
        }

        Assert.fail("Failed to scroll to element: " + locator);
    }

    public void removeAds() {
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "const selectors = [" +
                            "'ins.adsbygoogle'," +
                            "'iframe[id^=\"aswift\"]'," +
                            "'div[id^=\"aswift\"]'," +
                            "'#google_ads_rf'," +
                            "'.adsbygoogle'," +
                            "'iframe[src*=\"googleads\"]'," +
                            "'.vignette-fixed'," +
                            "'#ad_unit'," +
                            "'.ad-slot'," +
                            "'div[id^=\"google_ads_iframe\"]'," +
                            "'div[style*=\"position: fixed\"]'," +
                            "'div[class*=\"sticky\"]'," +
                            "'div[id*=\"sticky\"]'" +
                            "];" +
                            "selectors.forEach(selector => {" +
                            "document.querySelectorAll(selector).forEach(el => {" +
                            "el.style.visibility='hidden';" +
                            "el.style.display='none';" +
                            "el.style.pointerEvents='none';" +
                            "});" +
                            "});"
            );

            ((JavascriptExecutor) driver).executeScript(
                    "document.body.style.overflow='auto'; document.documentElement.style.overflow='auto';"
            );

            String currentUrl = driver.getCurrentUrl();
            if (currentUrl.contains("#google_vignette")) {
                driver.get(currentUrl.split("#")[0]);
            }
        } catch (Exception ignored) {
        }
    }

    public void click(By locator, int seconds) {
        removeAds();
        scrollToCenter(locator, seconds);

        try {
            WebElement element = getwait(seconds).until(ExpectedConditions.elementToBeClickable(locator));
            element.click();
        } catch (ElementClickInterceptedException | StaleElementReferenceException e) {
            WebElement element = getwait(seconds).until(ExpectedConditions.presenceOfElementLocated(locator));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    public void smartClick(By locator) {
        int count = driver.findElements(locator).size();

        for (int i = 0; i < count; i++) {
            try {
                WebElement element = driver.findElements(locator).get(i);

                if (element.isDisplayed() && element.isEnabled()) {
                    try {
                        element.click();
                        return;
                    } catch (Exception e) {
                        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
                        return;
                    }
                }
            } catch (StaleElementReferenceException e) {
                i--;
            } catch (Exception ignored) {
            }
        }

        Assert.fail("Could not click on element: " + locator);
    }

    public void rightClick(By locator, int seconds) {
        removeAds();
        scrollToCenter(locator, seconds);
        WebElement btn = getwait(seconds).until(ExpectedConditions.elementToBeClickable(locator));
        actions.contextClick(btn).perform();
    }

    public void clickUntilGone(By locator, int maxRetries) {
        for (int i = 0; i < maxRetries; i++) {
            List<WebElement> elements = driver.findElements(locator);

            if (elements.isEmpty()) {
                return;
            }

            try {
                if (!elements.get(0).isDisplayed()) {
                    return;
                }
            } catch (StaleElementReferenceException e) {
                return;
            }

            try {
                removeAds();
                scrollToCenter(locator, 5);
                WebElement element = getwait(5).until(ExpectedConditions.elementToBeClickable(locator));
                element.click();
                getwait(4).until(ExpectedConditions.invisibilityOfElementLocated(locator));
                return;
            } catch (TimeoutException | ElementClickInterceptedException | StaleElementReferenceException e) {
                try {
                    WebElement element = driver.findElement(locator);
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
                    getwait(4).until(ExpectedConditions.invisibilityOfElementLocated(locator));
                    return;
                } catch (Exception ignored) {
                }
            }
        }

        Assert.fail("Element " + locator + " is still displayed after " + maxRetries + " attempts!");
    }

    public void sendKeys(By locator, String text, int seconds) {
        removeAds();
        scrollToCenter(locator, seconds);

        WebElement field = getwait(seconds).until(ExpectedConditions.elementToBeClickable(locator));

        try {
            field.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", field);
        }

        field.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        field.sendKeys(Keys.DELETE);
        field.sendKeys(text);
    }

    public void sendNumbers(By locator, int numbers, int seconds) {
        WebElement field = getwait(seconds).until(ExpectedConditions.elementToBeClickable(locator));
        scrollToCenter(locator, seconds);
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        field.sendKeys(Keys.DELETE);
        field.sendKeys(String.valueOf(numbers));
    }

    public void uploadFile(By locator, String fileName, int seconds) throws IOException {
        WebElement uploadElement = getwait(seconds)
                .until(ExpectedConditions.presenceOfElementLocated(locator));

        Path rawPath = Paths.get(System.getProperty("user.dir"), "src", "test", "resources", fileName)
                .toAbsolutePath()
                .normalize();

        File file = rawPath.toFile();

        if (!file.exists() || !file.isFile()) {
            Assert.fail("File not found: " + rawPath);
        }

        String cleanPath = file.getCanonicalPath();

        uploadElement.sendKeys(cleanPath);
    }

    public void selectdropdownbyvisibletext(By locator, String visibleText, int seconds) {
        WebElement dropdown = getwait(seconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
        new Select(dropdown).selectByVisibleText(visibleText);
    }

    public void selectdropdownbyvalue(By locator, String value, int seconds) {
        WebElement dropdown = getwait(seconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
        new Select(dropdown).selectByValue(value);
    }

    public void selectdropdownbycontain(By locator, String text, int seconds) {
        WebElement dropdown = getwait(seconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
        Select select = new Select(dropdown);

        for (WebElement option : select.getOptions()) {
            if (option.getText().contains(text)) {
                option.click();
                return;
            }
        }

        Assert.fail("No option contains text: " + text);
    }

    public void selectDropdownByIndex(By locator, int index, int seconds) {
        WebElement dropdown = getwait(seconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
        new Select(dropdown).selectByIndex(index);
    }

    public void swipeRight(By locator, int seconds) {
        scrollToElement(locator, seconds);

        WebElement element = getwait(seconds)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));

        int width = element.getSize().getWidth();

        getActions()
                .clickAndHold(element)
                .moveByOffset((int)(width * 0.6), 0)
                .release()
                .perform();
    }

    public void swipeLeft(By locator, int seconds) {
        scrollToElement(locator, seconds);

        WebElement element = getwait(seconds)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));

        int width = element.getSize().getWidth();

        getActions()
                .clickAndHold(element)
                .moveByOffset(-(int)(width * 0.6), 0)
                .release()
                .perform();
    }

    public void dragAndDrop(By sourceLocator, By targetLocator, int seconds) {
        scrollToElement(sourceLocator, seconds);
        scrollToElement(targetLocator, seconds);

        WebElement source = getwait(seconds)
                .until(ExpectedConditions.visibilityOfElementLocated(sourceLocator));

        WebElement target = getwait(seconds)
                .until(ExpectedConditions.visibilityOfElementLocated(targetLocator));

        try {
            getActions().dragAndDrop(source, target).perform();
        } catch (Exception e) {
            getActions()
                    .clickAndHold(source)
                    .moveToElement(target)
                    .pause(Duration.ofMillis(500))
                    .release()
                    .perform();
        }
    }

    public void checkCheckbox(By locator, int seconds) {
        WebElement checkbox = getwait(seconds).until(ExpectedConditions.elementToBeClickable(locator));
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public void uncheckCheckbox(By locator, int seconds) {
        WebElement checkbox = getwait(seconds).until(ExpectedConditions.elementToBeClickable(locator));
        if (checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public void selectRadioButton(By locator, int seconds) {
        WebElement radio = getwait(seconds).until(ExpectedConditions.elementToBeClickable(locator));
        if (!radio.isSelected()) {
            radio.click();
        }
    }

    public void switchToWindowByTitle(String windowTitle) {
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
            if (driver.getTitle().contains(windowTitle)) {
                return;
            }
        }

        Assert.fail("No window found with title containing: " + windowTitle);
    }

    public void switchToWindowByHandle(String windowHandle) {
        driver.switchTo().window(windowHandle);
    }

    public void closeCurrentWindow() {
        driver.close();
    }

    public void acceptAlert() {
        getwait(DEFAULT_WAIT).until(ExpectedConditions.alertIsPresent()).accept();
    }

    public void dismissAlert() {
        getwait(DEFAULT_WAIT).until(ExpectedConditions.alertIsPresent()).dismiss();
    }

    public String getAlertText() {
        return getwait(DEFAULT_WAIT).until(ExpectedConditions.alertIsPresent()).getText();
    }

    public void sendTextToAlert(String text) {
        Alert alert = getwait(DEFAULT_WAIT).until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
    }

    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}