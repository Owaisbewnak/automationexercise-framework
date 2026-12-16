package pages;

public class LoginPage extends BasePage {

    public void login(String email, String password) {
        app.type("loginEmail_css", email);
        app.type("loginPassword_css", password);
        app.click("loginButton_css");
        app.waitforWebPageToLoad();
    }

    public boolean isErrorVisible() {
        return app.isElementDisplayedQuiet("loginError_xpath");
    }
}