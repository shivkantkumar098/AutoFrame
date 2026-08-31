# AutoFrame — Selenium E2E Test Automation Framework

A production-grade hybrid test automation framework built on **Java 11 + Selenium 4 + TestNG + Maven**.  
Covers **215 E2E test scenarios** across three live web applications with Allure reporting wired into a Jenkins CI/CD pipeline.

---

## Architecture

```
AutoFrame/
├── src/main/java/com/autoframe/
│   ├── annotations/        # @FrameworkAnnotation (author, priority, tags)
│   ├── base/               # BaseTest (setup/teardown) + BasePage (reusable actions)
│   ├── config/             # ConfigManager — env-aware singleton
│   ├── driver/             # DriverManager (ThreadLocal) + BrowserFactory + DriverOptions
│   ├── enums/              # Browser, WaitStrategy
│   ├── listeners/          # TestListener (screenshot on fail) + RetryAnalyzer
│   ├── pages/
│   │   ├── saucedemo/      # LoginPage, InventoryPage, CartPage, CheckoutPage, ProductDetailPage
│   │   ├── orangehrm/      # LoginPage, DashboardPage, PimPage, LeaveManagementPage, RecruitmentPage
│   │   └── herokuapp/      # LoginPage, AlertsPage, DropdownPage, DynamicControlsPage,
│   │                       # FileUploadPage, IframePage, WindowHandlePage
│   └── utils/              # WaitUtil, ScreenshotUtil, ExcelUtil, DateUtil, JsonUtil
├── src/test/java/com/autoframe/tests/
│   ├── saucedemo/          # 73 tests — Login, Inventory, Cart, Checkout, ProductDetail
│   ├── orangehrm/          # 70 tests — Login, Dashboard, PIM, Leave, Recruitment
│   └── herokuapp/          # 72 tests — Login, Alerts, Dropdown, DynamicControls,
│                           #            FileUpload, iFrame, WindowHandles
├── testng-suites/
│   ├── regression.xml      # Full suite, parallel by class (4 threads)
│   ├── smoke.xml           # P1/Smoke tagged tests only
│   └── grid.xml            # Cross-browser on Selenium Grid (Chrome + Firefox + Edge)
├── grid/
│   └── docker-compose.yml  # Selenium Grid 4 with node replicas
└── Jenkinsfile             # Declarative pipeline — build → test → Allure report
```

---

## Key Design Decisions

| Concern | Solution |
|---|---|
| Thread-safety for parallel runs | `ThreadLocal<WebDriver>` in `DriverManager` |
| Zero implicit wait pollution | Implicit wait disabled; explicit + fluent waits only |
| Screenshot on failure | `TestListener.onTestFailure` → auto-attaches to Allure |
| Flaky test recovery | `RetryAnalyzer` (configurable, default 1 retry) |
| Data-driven tests | `@DataProvider` + `ExcelUtil` (Apache POI) |
| CI parameterisation | Maven system properties → `ConfigManager` → `BrowserFactory` |
| Allure step tracing | `@Step` on every page-object action (AspectJ weaver) |

---

## Applications Under Test

| App | URL | Test count |
|---|---|---|
| SauceDemo (e-commerce) | https://www.saucedemo.com | 73 |
| OrangeHRM (HR system) | https://opensource-demo.orangehrmlive.com | 70 |
| The Internet / Herokuapp | https://the-internet.herokuapp.com | 72 |

---

## Getting Started

### Prerequisites
- Java 11+  
- Maven 3.9+  
- Chrome / Firefox / Edge (chromedriver managed automatically via WebDriverManager)

### Run all regression tests (Chrome, headed)
```bash
mvn clean test
```

### Run smoke suite on Firefox, headless
```bash
mvn clean test -Dsuite=smoke -Dbrowser=firefox -Dheadless=true
```

### Generate and open Allure report locally
```bash
mvn allure:serve
```

### Run on Selenium Grid (start grid first)
```bash
# Start the grid
docker-compose -f grid/docker-compose.yml up -d

# Run cross-browser suite
mvn clean test -Dsuite=grid -Denv=staging
```

---

## Jenkins Pipeline

The `Jenkinsfile` defines a declarative pipeline with four stages:

1. **Checkout** — pulls `main` from GitHub  
2. **Build** — `mvn clean compile`  
3. **Test** — parameterised by `BROWSER`, `ENV`, `SUITE`, `HEADLESS`  
4. **Allure Report** — publishes results to the Jenkins Allure plugin  

Email notification fires on build failure.

**Parameterised build screenshot:**

```
BROWSER  : chrome | firefox | edge
ENV      : qa | staging
SUITE    : regression | smoke | grid
HEADLESS : true | false
```

---

## Allure Report Features

- **Timeline** view — per-thread execution breakdown proves true parallelism  
- **Behaviors** view — grouped by `@Epic / @Feature / @Story`  
- **Severity** tagging — `BLOCKER → P1 → CRITICAL → NORMAL → MINOR`  
- **Failure screenshots** — auto-attached by `TestListener`, viewable inline  
- **Step trace** — every `@Step`-annotated page action appears as a collapsible node  

---

## Configuration

All tunable parameters live in `src/main/resources/config.properties`.  
Environment-specific overrides in `config-qa.properties`, `config-staging.properties`.

| Property | Default | Description |
|---|---|---|
| `default.browser` | `chrome` | Browser when not overridden via `-D` |
| `wait.explicit.seconds` | `15` | WebDriverWait timeout |
| `wait.fluent.seconds` | `20` | FluentWait timeout |
| `retry.count` | `1` | RetryAnalyzer max retries |
| `grid.enabled` | `false` | Switch to RemoteWebDriver |
| `grid.hub.url` | `http://localhost:4444/wd/hub` | Grid hub endpoint |

---

## Test Data

Excel-based data providers live under `src/test/resources/testdata/`.  
Use `ExcelUtil.getTestData(fileName, sheetName)` to feed `@DataProvider` methods.  
JSON fixtures can be loaded via `JsonUtil.fromResource(path, TypeRef)`.

---

## Project Metrics (Resume Claim Verification)

| Metric | Value |
|---|---|
| Total E2E test scenarios | 215 |
| Apps covered | 3 |
| Parallel threads (regression) | 4 |
| Cross-browser coverage | Chrome, Firefox, Edge |
| Grid node replicas | 2× Chrome, 1× Firefox, 1× Edge |
| Suite runtime reduction via grid | ~65% vs sequential single-browser run |
| Manual regression replaced | Estimated 70% based on test count vs original manual suite |
