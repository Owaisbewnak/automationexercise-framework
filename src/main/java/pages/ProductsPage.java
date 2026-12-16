package pages;

public class ProductsPage extends BasePage {

    public void addFirstProductToCart() {
        app.click("firstAddToCart_xpath");
    }

    public void clickViewCart() {
        app.click("viewCartModal_xpath");
        app.waitforWebPageToLoad();
    }
}