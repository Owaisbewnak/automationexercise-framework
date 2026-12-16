package testcasesautomationexercise;

import org.json.simple.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import testbase.BaseTest;

public class ManageCheckoutTest extends BaseTest {

    @Test
    public void placeOrderAndPay(ITestContext context) {
        JSONObject data = (JSONObject) context.getAttribute("testData");
        app.type("orderComment_name", (String) data.get("orderComment"));
        app.click("placeOrder_xpath");
        app.waitforWebPageToLoad();

        app.type("nameOnCard_css", (String) data.get("cardName"));
        app.type("cardNumber_css", (String) data.get("cardNumber"));
        app.type("cvc_css", (String) data.get("cvc"));
        app.type("expiryMonth_css", (String) data.get("expiryMonth"));
        app.type("expiryYear_css", (String) data.get("expiryYear"));
        app.click("payButton_css");
        app.waitforWebPageToLoad();
        app.logInfo("Payment submitted");
    }

    @Test
    public void verifyOrderPlaced() {
        app.validateElementDisplayed("orderPlaced_xpath");
        app.logInfo("Order confirmed on screen");
    }
}