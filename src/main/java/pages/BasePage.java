package pages;

import keywords.ApplicationKeywords;

public abstract class BasePage {
    protected final ApplicationKeywords app;

    protected BasePage() {
        this.app = ApplicationKeywords.get();
    }
}