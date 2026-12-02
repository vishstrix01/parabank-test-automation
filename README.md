# ParaBank Test Automation

![ParaBank Tests](https://github.com/vishstrix01/parabank-test-automation/actions/workflows/tests.yml/badge.svg)

End-to-end UI and API test automation for [ParaBank](https://parabank.parasoft.com/parabank/index.htm), a demo online banking application by Parasoft. The suite covers customer registration, login, opening accounts, fund transfers and bill payments. It checks that account balances change by exactly the right amount after each transaction, and that the REST API reports the same accounts and balances as the UI.

## Tech stack

- Java 17
- Selenium WebDriver 4
- REST Assured
- TestNG
- Maven
- ExtentReports (HTML reporting)
- GitHub Actions (CI)

## Framework features

- **Page Object Model**: each ParaBank page has its own class with its locators and actions
- **API client layer**: REST Assured calls are kept in `BankApiClient`, separate from the tests
- **UI + API cross-checks**: a transfer done in the browser is verified through the REST API
- **Config-driven**: base URL, API URL, browser, headless mode and timeout live in `config.properties`, and any value can be overridden from the command line (for example `-Dheadless=true`)
- **ThreadLocal WebDriver** via a `DriverFactory`, ready for parallel execution
- **Explicit waits** in a shared `BasePage`, with handling for content that loads after the page (account tables, dropdowns)
- **Data-driven tests** with TestNG DataProviders (account types, bill payees and amounts)
- **Unique test data per run**, so UI tests don't depend on pre-existing users
- **Balance verification with BigDecimal**, so money values are compared exactly
- **Screenshots on failure**, saved as files and embedded in the HTML report
- **Retry analyzer** applied to the whole suite through a TestNG annotation transformer
- **CI**: every push runs the full suite in headless Chrome on GitHub Actions and uploads the report

## Test coverage

| Module | Type | Tests | What is verified |
|---|---|---|---|
| Registration | UI | 1 | New customer can register and sees the welcome message |
| Login | UI | 4 | Valid login, wrong password, unknown user, empty credentials |
| Open Account | UI | 2 | Checking and Savings accounts open and appear in the overview |
| Transfer Funds | UI | 1 | Exact amount leaves one account and arrives in the other |
| Bill Pay | UI | 3 | Electricity, water and gas bills: confirmation details and balance reduced by the bill amount |
| Login and Accounts API | API | 3 | Valid login returns the customer, wrong password returns a 4xx error, accounts endpoint returns only the customer's own accounts |
| UI / API consistency | UI + API | 1 | After a UI transfer, the API lists the same accounts with the same balances as the UI |
| **Total** | | **15** | |

## Project structure

```
src
├── main/java/com/testverse/parabank
│   ├── config      ConfigReader
│   ├── pages       BasePage, RegisterPage, LoginPage, AccountsOverviewPage,
│   │               OpenAccountPage, TransferFundsPage, BillPayPage
│   └── utils       DriverFactory, UserData, ScreenshotUtil, ExtentManager
└── test
    ├── java/com/testverse/parabank
    │   ├── api     BankApiClient
    │   ├── base    BaseTest, RetryAnalyzer, RetryTransformer
    │   └── tests   RegisterTest, LoginTest, OpenAccountTest, TransferFundsTest,
    │               BillPayTest, LoginApiTest, UiApiConsistencyTest
    └── resources   config.properties, testng.xml
```

## How to run

Requirements: Java 17, Maven and Google Chrome.

```bash
# Run the full suite
mvn clean test

# Run without opening a browser window
mvn clean test -Dheadless=true

# Run a single test class
mvn clean test -Dtest=TransferFundsTest

# Run only the API tests (no browser needed)
mvn clean test -Dtest=LoginApiTest
```

After a run, open `reports/ParaBank-Report.html` to see the HTML report. Screenshots of any failures are saved in `screenshots/`.

## Continuous integration

The workflow in `.github/workflows/tests.yml` runs on every push to `main`. The HTML report and screenshots are attached to each run as a downloadable artifact named `parabank-test-report`.

## Observations

- Accounts on the shared demo customer show negative balances, so the application appears to allow overdrafts. These tests therefore create a fresh customer for each UI scenario instead of relying on shared data.

## Author

**Vishal Parvatikar**, QA Automation Engineer
GitHub: [vishstrix01](https://github.com/vishstrix01)