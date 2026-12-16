package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import keywords.ApplicationKeywords;
import pages.CartPage;
import pages.CheckoutPage;

public class CheckoutSteps {

    private final ApplicationKeywords app;
    private final CartPage cartPage;
    private final CheckoutPage checkoutPage;

    public CheckoutSteps(ApplicationKeywords app) {
        this.app = app;
        this.cartPage = new CartPage();
        this.checkoutPage = new CheckoutPage();
    }

    @When("I proceed to checkout")
    public void proceedToCheckout() {
        cartPage.proceedToCheckout();
    }

    @When("I place the order with comment {string}")
    public void placeOrder(String comment) {
        checkoutPage.placeOrder(comment);
    }

    @When("I pay with name {string}, card {string}, cvc {string}, expiry month {string}, expiry year {string}")
    public void pay(String name, String card, String cvc, String month, String year) {
        checkoutPage.payWithCard(name, card, cvc, month, year);
    }

    @Then("the order should be confirmed")
    public void verifyOrderConfirmed() {
        if (!checkoutPage.isOrderPlaced()) {
            app.reportFailure("Order was not placed");
        }
    }
}