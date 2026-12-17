package keywords;

import java.io.File;
import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import io.github.bonigarcia.wdm.WebDriverManager;
import reports.ExtentManager;

public class GenericKeywords {

    protected static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    protected static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();
    protected static final ThreadLocal<SoftAssert> SOFT_ASSERT = new ThreadLocal<>();
    protected static final ThreadLocal<Properties> PROP = new ThreadLocal<>();

    public WebDriver getDriver() { return DRIVER.get(); }
    public ExtentTest getTest() { return TEST.get(); }
    public SoftAssert getSoftAssert() { return SOFT_ASSERT.get(); }
    public Properties getProp() { return PROP.get(); }

    public void initProperties() {
        if (PROP.get() == null) {
            Properties p = new Properties();
            String path = System.getProperty("user.dir") + "/src/test/resources/Project.properties";
            try (FileInputStream fs = new FileInputStream(path)) {
                p.load(fs);
            } catch (Exception e) {
                throw new RuntimeException("Could not load Project.properties from " + path, e);
            }
            PROP.set(p);
        }
        SOFT_ASSERT.set(new SoftAssert());
    }

    public void setReport(ExtentTest test) {
        TEST.set(test);
    }

    public void openBrowser(String browserKey) {
        String browserName = getProp().getProperty(browserKey);
        logInfo("Opening Browser -- " + browserName);

        boolean headless = Boolean.parseBoolean(
                System.getProperty("headless", getProp().getProperty("headless", "false")));

        if (browserName.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-infobars");
            options.addArguments("--disable-extensions");
            options.addArguments("--disable-notifications");
            options.addArguments("--ignore-certificate-errors");
            
            if (headless) {
                options.addArguments("--headless=new");
                options.addArguments("--window-size=1920,1080");
                options.addArguments("--disable-gpu");
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");
                options.addArguments("--disable-blink-features=AutomationControlled");
                options.addArguments("--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) "
                        + "AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
                options.setExperimentalOption("excludeSwitches",
                        java.util.Collections.singletonList("enable-automation"));
                options.setExperimentalOption("useAutomationExtension", false);
            }
            DRIVER.set(new ChromeDriver(options));
        } else {
            throw new RuntimeException("Unsupported browser: " + browserName);
        }
        getDriver().manage().window().maximize();
        getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
    }

    public void openURL(String urlKey) {
        logInfo("Opening Web URL : " + getProp().getProperty(urlKey));
        getDriver().get(getProp().getProperty(urlKey));
    }

    public void quitDriver() {
        if (getDriver() != null) {
            getDriver().quit();
            DRIVER.remove();
        }
    }

    public void click(String locatorKey) {
        logInfo("Performing click on locator: " + getProp().getProperty(locatorKey));
        WebElement element = getElement(locatorKey);
        try {
            new WebDriverWait(getDriver(), Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(element));
            ((JavascriptExecutor) getDriver())
                    .executeScript("arguments[0].scrollIntoView({block:'center',inline:'nearest'});", element);
            element.click();
        } catch (ElementClickInterceptedException e) {
            logError("Normal click intercepted, performing JS click: " + locatorKey);
            ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", element);
        }
    }

    public void type(String locatorKey, String value) {
        logInfo("Typing Text : " + value + " in locator : " + getProp().getProperty(locatorKey));
        getElement(locatorKey).sendKeys(value);
    }

    public void clear(String locatorKey) {
        logInfo("Clear the Default Text From : " + locatorKey);
        getElement(locatorKey).clear();
    }

    public void selectByVisibleText(String locatorKey, String value) {
        logInfo("Selecting : " + value);
        new Select(getElement(locatorKey)).selectByVisibleText(value);
    }

    public WebElement getElement(String locatorKey) {
        if (!isElementPresent(locatorKey)) {
            System.out.println("Element is not present : " + locatorKey);
        }
        if (!isElementVisible(locatorKey)) {
            System.out.println("Element is not visible : " + locatorKey);
        }
        return getDriver().findElement(getLocator(locatorKey));
    }

    public List<WebElement> getElements(String locatorKey) {
        return getDriver().findElements(getLocator(locatorKey));
    }

    public String getText(String locatorKey) {
        logInfo("Getting text from : " + locatorKey);
        return getElement(locatorKey).getText();
    }

    public boolean isElementPresent(String locatorKey) {
        try {
            new WebDriverWait(getDriver(), Duration.ofSeconds(30))
                    .until(ExpectedConditions.presenceOfElementLocated(getLocator(locatorKey)));
            return true;
        } catch (Exception e) {
            reportFailure("Unable to locate Element with Locator : " + getLocator(locatorKey));
            return false;
        }
    }

    public boolean isElementVisible(String locatorKey) {
        try {
            new WebDriverWait(getDriver(), Duration.ofSeconds(30))
                    .until(ExpectedConditions.visibilityOfElementLocated(getLocator(locatorKey)));
            return true;
        } catch (Exception e) {
            reportFailure(e.getMessage());
            return false;
        }
    }

    /** Non-failing check - use for negative assertions (is error shown, etc.). */
    public boolean isElementDisplayedQuiet(String locatorKey) {
        try {
            return getDriver().findElement(getLocator(locatorKey)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public By getLocator(String locatorKey) {
        String value = getProp().getProperty(locatorKey);
        if (value == null) {
            throw new RuntimeException("Locator key not found in Project.properties: " + locatorKey);
        }
        if (locatorKey.endsWith("_id")) return By.id(value);
        if (locatorKey.endsWith("_xpath")) return By.xpath(value);
        if (locatorKey.endsWith("_css")) return By.cssSelector(value);
        if (locatorKey.endsWith("_linkText")) return By.linkText(value);
        if (locatorKey.endsWith("_partialLinkText")) return By.partialLinkText(value);
        if (locatorKey.endsWith("_name")) return By.name(value);
        if (locatorKey.endsWith("_className")) return By.className(value);
        if (locatorKey.endsWith("_tagName")) return By.tagName(value);
        throw new RuntimeException("Unknown locator suffix for key: " + locatorKey);
    }

    public void logInfo(String msg) {
        if (getTest() != null) getTest().log(Status.INFO, msg);
        System.out.println("[INFO] " + msg);
    }

    public void logError(String msg) {
        if (getTest() != null) getTest().log(Status.FAIL, msg);
        System.err.println("[ERROR] " + msg);
    }
    public void logSkip(String msg) {
        if (getTest() != null) getTest().log(Status.SKIP, msg);
        System.out.println("[SKIP] " + msg);
    }

    public void reportFailure(String msg, boolean isCriticalFailure) {
        logError(msg);
        takeScreenShot();
        getSoftAssert().fail(msg);
        if (isCriticalFailure) {
            try {
                if (Reporter.getCurrentTestResult() != null
                        && Reporter.getCurrentTestResult().getTestContext() != null) {
                    Reporter.getCurrentTestResult().getTestContext()
                            .setAttribute("isCriticalFailure", "true");
                }
            } catch (Exception ignored) {
            }
            reportAll();
        }
    }

    public void reportFailure(String msg) {
        reportFailure(msg, false);
    }

    public void reportAll() {
        getSoftAssert().assertAll();
    }

    public void takeScreenShot() {
        try {
            Date now = new Date();
            String file = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(now) + ".png";
            File src = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
            File dest = new File(ExtentManager.screenShotPath + File.separator + file);
            FileUtils.copyFile(src, dest);
            if (getTest() != null) {
                getTest().log(Status.FAIL, MarkupHelper.createLabel("Screenshot", ExtentColor.RED));
                getTest().log(Status.FAIL,
                        "<img src='" + dest.getAbsolutePath() + "' style='width:100%;' />");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void waitforWebPageToLoad() {
        try {
            JavascriptExecutor js = (JavascriptExecutor) getDriver();
            for (int i = 0; i < 10; i++) {
                if ("complete".equals(js.executeScript("return document.readyState;"))) break;
                wait(1);
            }
        } catch (Exception ignored) {}
    }

    public void wait(int seconds) {
        try { Thread.sleep(seconds * 1000L); } catch (Exception e) { e.printStackTrace(); }
    }
}