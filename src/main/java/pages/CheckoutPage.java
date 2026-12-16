package pages;

public class CheckoutPage extends BasePage {

    public void placeOrder(String comment) {
        app.type("orderComment_name", comment);
        app.click("placeOrder_xpath");
        app.waitforWebPageToLoad();
    }

    public void payWithCard(String name, String cardNumber, String cvc, String month, String year) {
        app.type("nameOnCard_css", name);
        app.type("cardNumber_css", cardNumber);
        app.type("cvc_css", cvc);
        app.type("expiryMonth_css", month);
        app.type("expiryYear_css", year);
        app.click("payButton_css");
        app.waitforWebPageToLoad();
    }

    public boolean isOrderPlaced() {
        return app.isElementDisplayedQuiet("orderPlaced_xpath");
    }
}