package keywords;

import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class ValidationKeywords extends GenericKeywords {

    public void validateTitle(String expectedTitle) {
        logInfo("Expected Title : " + expectedTitle);
        Assert.assertEquals(getDriver().getTitle(), expectedTitle);
    }

    public void validateSelectedValueInDropDown(String locatorKey, String value) {
        Select dropdown = new Select(getElement(locatorKey));
        String selected = dropdown.getFirstSelectedOption().getText();
        logInfo("Selected Value in DropDown : " + selected);
        if (!selected.equals(value)) {
            reportFailure("Expected '" + value + "' but selected '" + selected + "'", true);
        }
    }

    public void validateSelectedValueNotInDropDown(String locatorKey, String value) {
        Select dropdown = new Select(getElement(locatorKey));
        String selected = dropdown.getFirstSelectedOption().getText();
        if (selected.equals(value)) {
            reportFailure("Value '" + value + "' should not be selected", true);
        }
    }

    public void validateText(String locatorKey, String expectedText) {
        String actual = getElement(locatorKey).getText().trim();
        logInfo("Actual text : " + actual + " | Expected : " + expectedText);
        if (!actual.contains(expectedText)) {
            reportFailure("Text mismatch. Actual : '" + actual
                    + "', expected to contain : '" + expectedText + "'");
        }
    }

    public void validateElementDisplayed(String locatorKey) {
        if (!isElementVisible(locatorKey)) {
            // isElementVisible already calls reportFailure on timeout
        }
    }
}