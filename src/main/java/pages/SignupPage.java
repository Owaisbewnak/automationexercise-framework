package pages;

import java.util.UUID;

public class SignupPage extends BasePage {

    public String generateEmail() {
        return "qa_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
    }

    public boolean isQueueFullPage() {
        try {
            String page = app.getDriver().getPageSource().toLowerCase();
            return page.contains("queue full")
                    || page.contains("under heavy load")
                    || page.contains("too many people are accessing");
        } catch (Exception e) {
            return false;
        }
    }

    public void startSignup(String name, String email) {
        app.type("signupName_css", name);
        app.type("signupEmail_css", email);
        app.click("signupButton_css");
        app.waitforWebPageToLoad();
    }

    public void completeSignupForm(String name, String email, String password) {
        app.click("signupGenderMr_id");
        app.type("signupPassword_id", password);
        app.type("signupFirstname_id", name);
        app.type("signupLastname_id", "Test");
        app.type("signupAddress_id", "123 Test Street");
        app.selectByVisibleText("signupCountry_id", "India");
        app.type("signupState_id", "Maharashtra");
        app.type("signupCity_id", "Pune");
        app.type("signupZipcode_id", "411001");
        app.type("signupMobile_id", "9999999999");
        app.click("createAccountButton_css");
        app.waitforWebPageToLoad();
    }

    public boolean isAccountCreated() {
        return app.isElementDisplayedQuiet("accountCreated_xpath");
    }

    public void clickContinue() {
        app.click("continueButton_css");
        app.waitforWebPageToLoad();
    }
}