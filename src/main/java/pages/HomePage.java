package pages;

public class HomePage extends BasePage {
    public void goToLogin() {
        app.click("loginLink_xpath");
        app.waitforWebPageToLoad();
    }

    public void goToProducts() {
        app.click("productsLink_xpath");
        app.waitforWebPageToLoad();
    }

    public void goToCart() {
        app.click("cartLink_xpath");
        app.waitforWebPageToLoad();
    }

    public void logout() {
        app.click("logoutLink_xpath");
        app.waitforWebPageToLoad();
    }

    public boolean isLoggedIn() {
        return app.isElementDisplayedQuiet("loggedInAs_xpath");
    }
}