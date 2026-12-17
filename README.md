# AutomationExercise Framework

[![AutomationExercise CI](https://github.com/Owaisbewnak/automationexercise-framework/actions/workflows/ci.yml/badge.svg)](https://github.com/Owaisbewnak/automationexercise-framework/actions/workflows/ci.yml)

Java 11 · Selenium 4 · TestNG · Cucumber 7 · ExtentReports 5 · RestAssured · Maven · GitHub Actions · Jenkins

UI + API test automation framework for [automationexercise.com](https://automationexercise.com), built with a keyword-driven layer on top of a Page Object Model, plus a Rediff-style JSON data-driven suite.

## Architecture

- `keywords/` — keyword layer: `GenericKeywords` → `ValidationKeywords` → `ApplicationKeywords` (ThreadLocal driver, explicit waits, Extent logging, SoftAssert)
- `pages/` — Page Object Model (`BasePage` + `HomePage`, `LoginPage`, `SignupPage`, `ProductsPage`, `CartPage`, `CheckoutPage`)
- `reports/` — `ExtentManager` (timestamped folder under `reports/` with `screenshots/`)
- `listner/` — `MyTestNGListener` (reads `ExtentTest` off `ITestContext`)
- `stepdefinitions/` — Cucumber steps + `Hooks` (`@Before`/`@After` per scenario, PicoContainer DI)
- `cucumberrunners/` — `CucumberRunner` (Cucumber + TestNG)
- `api/` — RestAssured tests (`ProductsApiTest`, `BrandsApiTest`)
- `runner/` + `testcasesautomationexercise/` — JSON data-driven runner (`JSONRunner`, `TestNGRunner`, `DataUtil`) and its test classes
- `testbase/` — `BaseTest` for API / data-driven lifecycle
- `Project.properties` — centralized locators (suffix convention `_id`, `_xpath`, `_css`, `_name`, …)

## Test suites

| Suite | Tests | Command |
|---|---|---|
| Cucumber UI + API | 8 | `mvn clean test -Dheadless=true` |
| JSON data-driven E2E | 6 | `mvn clean test -Pjson-suite -Dheadless=true` |

Cucumber scenarios: registration, valid login, invalid login, add to cart, full E2E register → cart → checkout → payment.
API tests: `/api/productsList`, `/api/searchProduct`, `/api/brandsList`.

## Run

```bash
# UI + API (headed)
mvn clean test

# UI + API (headless, CI mode)
mvn clean test -Dheadless=true

# Rediff-style JSON data-driven E2E suite
mvn clean test -Pjson-suite -Dheadless=true