package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import keywords.ApplicationKeywords;
import pages.CartPage;
import pages.HomePage;
import pages.ProductsPage;

public class CartSteps {

    private final ApplicationKeywords app;
    private final HomePage homePage;
    private final ProductsPage productsPage;
    private final CartPage cartPage;

    public CartSteps(ApplicationKeywords app) {
        this.app = app;
        this.homePage = new HomePage();
        this.productsPage = new ProductsPage();
        this.cartPage = new CartPage();
    }

    @When("I add the first product to the cart")
    public void addFirstProduct() {
        homePage.goToProducts();
        productsPage.addFirstProductToCart();
    }

    @When("I view the cart from the popup")
    public void viewCartFromPopup() {
        productsPage.clickViewCart();
    }

    @Then("the cart should contain at least {int} product")
    public void cartShouldContain(int expected) {
        int actual = cartPage.getProductCount();
        if (actual < expected) {
            app.reportFailure("Expected at least " + expected + " product(s), found " + actual);
        }
    }
}