# ParaBank Test Automation

![ParaBank Tests](https://github.com/vishstrix01/parabank-test-automation/actions/workflows/tests.yml/badge.svg)

End-to-end UI test automation for [ParaBank](https://parabank.parasoft.com/parabank/index.htm), a demo online banking application by Parasoft. The suite covers customer registration, login, opening accounts, fund transfers and bill payments, and checks that account balances change by exactly the right amount after each transaction.

## Tech stack

- Java 17
- Selenium WebDriver 4
- TestNG
- Maven
- ExtentReports (HTML reporting)
- GitHub Actions (CI)

## Framework features

- **Page Object Model**: each ParaBank page has its own class with its locators and actions
- **Config-driven**: base URL, browser, headless mode and timeout live in `config.properties`, and any value can be overridden from the command line (for example `-Dheadless=true`)
- **ThreadLocal WebDriver** via a `DriverFactory`, ready for parallel execution
- **Explicit waits** in a shared `BasePage`, with handling for content that loads after the page (account tables, dropdowns)
- **Data-driven tests** with TestNG DataProviders (account types, bill payees and amounts)
- **Unique test data per run**, so tests don't depend on pre-existing users
- **Balance verification with BigDecimal**, so money values are compared exactly
- **Screenshots on failure**, saved as files and embedded in the HTML report
- **Retry analyzer** applied to the whole suite through a TestNG annotation transformer
- **CI**: every push runs the full suite in headless Chrome on GitHub Actions and uploads the report

## Test coverage

| Module | Tests | What is verified |
|---|---|---|
| Registration | 1 | New customer can register and sees the welcome message |
| Login | 4 | Valid login, wrong password, unknown user, empty credentials |
| Open Account | 2 | Checking and Savings accounts open and appear in the overview |
| Transfer Funds | 1 | Exact amount leaves one account and arrives in the other |
| Bill Pay | 3 | Electricity, water and gas bills: confirmation details and balance reduced by the bill amount |
| **Total** | **11** | |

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
    │   ├── base    BaseTest, RetryAnalyzer, RetryTransformer
    │   └── tests   RegisterTest, LoginTest, OpenAccountTest,
    │               TransferFundsTest, BillPayTest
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
```

After a run, open `reports/ParaBank-Report.html` to see the HTML report. Screenshots of any failures are saved in `screenshots/`.

## Continuous integration

The workflow in `.github/workflows/tests.yml` runs on every push to `main`. The HTML report and screenshots are attached to each run as a downloadable artifact named `parabank-test-report`.

## Author

**Vishal Parvatikar**, QA Automation Engineer
GitHub: [vishstrix01](https://github.com/vishstrix01)