package testcasesautomationexercise;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import testbase.BaseTest;

public class ManageCartTest extends BaseTest {

    @Test
    public void addFirstProductToCart() {
        app.click("productsLink_xpath");
        app.waitforWebPageToLoad();
        app.click("firstAddToCart_xpath");
        app.wait(1);
        app.click("viewCartModal_xpath");
        app.waitforWebPageToLoad();
        app.logInfo("Added first product to cart and opened cart page");
    }

    @Test
    public void verifyProductInCart() {
        List<WebElement> rows = app.getElements("cartRows_css");
        if (rows.isEmpty()) {
            app.reportFailure("Cart is empty after adding product", true);
        } else {
            app.logInfo("Cart contains " + rows.size() + " product row(s)");
        }
    }

    @Test
    public void proceedToCheckout() {
        app.click("proceedToCheckout_xpath");
        app.waitforWebPageToLoad();
        app.logInfo("Proceeded to checkout");
    }
}