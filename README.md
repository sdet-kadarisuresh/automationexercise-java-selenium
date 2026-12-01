# AutomationExercise E-Commerce — Java 17 & Selenium 4 Framework

A clean, readable, open-source **Java 17 + Selenium WebDriver 4 + TestNG** automation framework built against **[AutomationExercise](https://automationexercise.com)**.

Designed for clarity and real-world maintainability: zero `Thread.sleep()`, thread-safe parallel execution via `ThreadLocal<WebDriver>`, native HTML5 form validation checks, cart line-item math assertions, file uploads/downloads, and Allure failure screenshots.

---

## Tech Stack

| Layer | Technology |
| :--- | :--- |
| **Language** | Java 17 |
| **Browser Automation** | Selenium WebDriver `4.26.0` (with Selenium Manager) |
| **Test Runner** | TestNG `7.10.2` (Groups + Parallel Class Execution) |
| **Assertions** | AssertJ `3.26.3` |
| **Reporting** | Allure TestNG `2.29.0` + Failure Screenshots |
| **Logging** | Log4j2 `2.24.1` |
| **Build & CI** | Maven `3.9+` & GitHub Actions |

---

## Project Structure

```text
automationexercise-java-selenium/
├── .github/workflows/ci.yml              # GitHub Actions headless CI pipeline
├── pom.xml                               # Maven dependencies & Surefire config
└── src/
    ├── main/
    │   ├── java/com/ae/framework/
    │   │   ├── config/ConfigReader.java  # Properties + -D CLI override loader
    │   │   ├── driver/
    │   │   │   ├── DriverFactory.java    # Chrome, Firefox, Edge + download prefs
    │   │   │   └── DriverManager.java    # ThreadLocal<WebDriver> isolation
    │   │   ├── listeners/TestListener.java # Allure screenshot capture on fail
    │   │   ├── pages/                    # Clean Page Object Model classes
    │   │   └── utils/                    # WaitHelper, RandomData, PriceUtils
    │   └── resources/
    │       ├── config.properties
    │       └── log4j2.xml
    └── test/
        ├── java/com/ae/tests/
        │   ├── base/BaseTest.java
        │   ├── AuthenticationTest.java             # 7 tests (Register, Login, Negative, Logout)
        │   ├── ProductCatalogAndSearchTest.java    # 8 tests (Catalog, Search, Filters, Reviews)
        │   ├── CartAndPricingValidationTest.java   # 7 tests (Math, Qty, Persistence, Boundary)
        │   ├── CheckoutAndOrderTest.java           # 5 tests (E2E Checkout, Guest Guard, Payment, Invoice)
        │   ├── ContactAndSubscriptionTest.java     # 6 tests (Upload + Alert, Subscriptions, Negative)
        │   └── NavigationAndScrollValidationTest.java # 4 tests (Hero, Scroll Controls, 404 Route)
        └── resources/
            ├── test-data/sample-contact.txt
            └── testng-suites/ (smoke.xml, regression.xml, parallel.xml)
```

---

## Test Coverage Summary (37 Scenarios: Positive, Negative & Validations)

- **Authentication (`AuthenticationTest`)**: Full registration & account deletion cleanup, valid login, wrong password error, blank email HTML5 validation, duplicate email signup rejection, malformed email validation, logout session reset.
- **Catalog & Search (`ProductCatalogAndSearchTest`)**: Catalog load count, product metadata inspection, valid keyword search, non-existent keyword (`0` items), empty search boundary, category/brand sidebar filters, product review submission + blank review validation.
- **Cart & Pricing (`CartAndPricingValidationTest`)**: Multi-item line math (`unitPrice * qty == lineTotal`), custom quantity (`4`), row removal & empty cart banner, empty cart CTA link, recommended items carousel, guest-to-login cart persistence, zero-quantity validation.
- **Checkout & Orders (`CheckoutAndOrderTest`)**: Register-during-checkout, register-before-checkout, delivery/billing address verification, guest checkout modal guard, blank payment card negative validation, `invoice.txt` download verification.
- **Contact & Subscriptions (`ContactAndSubscriptionTest`)**: Contact Us file upload + JS alert acceptance, blank email negative validation, Home & Cart footer newsletter subscriptions, malformed subscription email check, Test Cases page navigation.
- **Navigation & Scroll (`NavigationAndScrollValidationTest`)**: Hero carousel branding, floating `#scrollUp` arrow verification, manual scroll-to-top, `404` unknown route resilience.

---

## Quick Start

```bash
# 1. Run Smoke Suite (Chrome Headless)
mvn test -DsuiteXmlFile=src/test/resources/testng-suites/smoke.xml -Dheadless=true

# 2. Run Full Regression Suite on Firefox
mvn test -DsuiteXmlFile=src/test/resources/testng-suites/regression.xml -Dbrowser=firefox -Dheadless=true

# 3. Run Parallel Class Suite (4 Threads)
mvn test -DsuiteXmlFile=src/test/resources/testng-suites/parallel.xml -Dheadless=true

# 4. Generate Allure HTML Report
mvn allure:serve
```
