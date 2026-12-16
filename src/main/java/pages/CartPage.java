package pages;

public class CartPage extends BasePage {

    public int getProductCount() {
        return app.getElements("cartRows_css").size();
    }

    public void proceedToCheckout() {
        app.click("proceedToCheckout_xpath");
        app.waitforWebPageToLoad();
    }
}