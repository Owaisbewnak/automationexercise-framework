package testcasesautomationexercise;

import org.json.simple.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import testbase.BaseTest;

public class ManageSessionTest extends BaseTest {

    @Test
    public void doSignupAndLogin(ITestContext context) {
        JSONObject data = (JSONObject) context.getAttribute("testData");
        String name = (String) data.get("name");
        String password = (String) data.get("password");
        String email = "qa_" + System.currentTimeMillis() + "@example.com";
        context.setAttribute("registeredEmail", email);

        app.logInfo("Registering new user :: " + email);
        app.openBrowser("browser_name");
        app.openURL("URL");
        app.waitforWebPageToLoad();

        app.click("loginLink_xpath");
        app.waitforWebPageToLoad();
        app.type("signupName_css", name);
        app.type("signupEmail_css", email);
        app.click("signupButton_css");
        app.waitforWebPageToLoad();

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

        app.validateElementDisplayed("accountCreated_xpath");
        app.click("continueButton_css");
        app.waitforWebPageToLoad();
        app.validateElementDisplayed("loggedInAs_xpath");
        app.logInfo("Signup and login successful");
    }
}