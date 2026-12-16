# AutomationExercise Framework

Java 11 · Selenium 4 · TestNG · Cucumber 7 · ExtentReports 5 · RestAssured · Maven · GitHub Actions

## Structure

- `keywords/` — keyword layer (GenericKeywords → ValidationKeywords → ApplicationKeywords), same pattern as the Rediff project
- `pages/` — Page Object Model classes for automationexercise.com
- `reports/` — `ExtentManager` (timestamped folder under `reports/`, screenshots subfolder)
- `listner/` — `MyTestNGListener` (reads ExtentTest off ITestContext)
- `stepdefinitions/` — Cucumber steps + Hooks (@Before/@After per scenario)
- `cucumberrunners/` — Cucumber TestNG runner
- `api/` — RestAssured tests (products, brands)
- `testbase/` — `BaseTest` for API test lifecycle
- `Project.properties` — centralized locators (suffix convention `_id`, `_xpath`, `_css`, `_name`, etc.)

## Run

```bash
mvn clean test                 # UI + API, headed (default)
mvn clean test -Dheadless=true # UI + API, headless (CI)