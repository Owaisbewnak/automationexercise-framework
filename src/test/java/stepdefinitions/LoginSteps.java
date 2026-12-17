package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import keywords.ApplicationKeywords;
import pages.HomePage;
import pages.LoginPage;
import pages.SignupPage;

public class LoginSteps {

    private final ApplicationKeywords app;
    private final HomePage homePage;
    private final LoginPage loginPage;
    private final SignupPage signupPage;
    private String registeredEmail;

    public LoginSteps(ApplicationKeywords app) {
        this.app = app;
        this.homePage = new HomePage();
        this.loginPage = new LoginPage();
        this.signupPage = new SignupPage();
    }

    @Given("I open the Automation Exercise home page")
    public void openHome() {
        app.openURL("URL");
        app.waitforWebPageToLoad();
    }

    @When("I register a new user {string} with email and password {string}")
    public void registerNewUser(String name, String password) {
        int attempts = 0;
        while (true) {
            attempts++;
            try {
                registeredEmail = signupPage.generateEmail();
                homePage.goToLogin();
                signupPage.startSignup(name, registeredEmail);
                signupPage.completeSignupForm(name, registeredEmail, password);
                app.validateElementDisplayed("accountCreated_xpath");
                signupPage.clickContinue();
                app.logInfo("Registered new user: " + registeredEmail);
                return;
            } catch (Exception e) {
                boolean queue = signupPage.isQueueFullPage();
                if (attempts >= 3 || !queue) {
                    throw e;
                }
                app.logInfo("Website queue full (heavy load). Waiting 10s and retrying signup (attempt "
                        + attempts + ")...");
                app.wait(10);
                app.openURL("URL");
                app.waitforWebPageToLoad();
            }
        }
    }

    @Then("I should be logged in")
    public void verifyLoggedIn() {
        app.validateElementDisplayed("loggedInAs_xpath");
    }

    @When("I log out")
    public void logout() {
        homePage.logout();
    }

    @When("I login with email {string} and password {string}")
    public void loginWith(String email, String password) {
        homePage.goToLogin();
        loginPage.login(email, password);
    }

    @When("I login with the registered email and password {string}")
    public void loginWithRegistered(String password) {
        homePage.goToLogin();
        loginPage.login(registeredEmail, password);
    }

    @Then("I should see a login error")
    public void verifyLoginError() {
        if (!loginPage.isErrorVisible()) {
            app.reportFailure("Login error message not shown");
        }
    }
}