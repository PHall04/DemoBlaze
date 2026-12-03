# DemoBlaze Automated Testing Framework

An automated UI test framework for the DemoBlaze demo e-commerce site (https://www.demoblaze.com), built with Serenity BDD, Cucumber and the Page Object Model.

## 1. Project Goal

The primary goal of this project is to build an automated, maintainable end-to-end regression test suite for the DemoBlaze web application (https://www.demoblaze.com/index.html).

Key objectives:

- Derive business requirements and User Stories from manual exploratory testing of the target website.
- Implement the Page Object Model (POM) to separate page structure and element locators from test logic.
- Implement Behaviour-Driven Development (BDD) using Cucumber Gherkin scenarios to provide clear traceability between user journeys and technical implementations.
- Collaborate using Scrum practices, Git feature branches, pull request peer reviews, and automated CI test execution.

## 2. Technology Stack

| Area | Tool | Version |
|---|---|---|
| Language | Java | JDK 21 |
| Automation framework | Serenity BDD (with Selenium WebDriver) | 3.9.8 (Selenium 4.10.0) |
| BDD engine | Cucumber JVM on the JUnit 5 Platform | 7.13.0 |
| Test platform | JUnit 5 (aligned via the JUnit BOM) | 5.9.3 |
| Driver management | WebDriverManager | 5.8.0 |
| Assertions | Hamcrest Matchers | 2.2 |
| Build tool | Apache Maven | 3.8 or higher |
| CI | GitHub Actions | - |
| Version control | Git, GitHub, GitHub Desktop | - |
| Target application | https://www.demoblaze.com | - |

### Dependency notes

Some versions are pinned deliberately. Changing them has broken the build before, so check these notes before upgrading anything.

- **JUnit BOM 5.9.3**: Serenity 3.9.8 is built against JUnit 5.9. Mixing in JUnit 5.10 causes a `NoClassDefFoundError` (`NamespacedHierarchicalStore$CloseAction`) and no tests run.
- **JUnit 4.13.2 (test scope)**: Serenity's Cucumber reporter needs a JUnit 4 class to record Scenario Outline example rows. Without it, outline rows error with `NoClassDefFoundError: org/junit/runners/ParentRunner` and are missing from the report. JUnit 4 tests are not run; the classes are only loaded.
- **WebDriverManager 5.8.0**: Serenity bundles an older version (5.3.2) that cannot resolve drivers for Chrome 115 and above, and falls back to ChromeDriver 114. Declaring 5.8.0 explicitly overrides it.
- **cucumber-junit-platform-engine**: required for the runner's `@IncludeEngines("cucumber")`. If it is missing, Maven reports `TestEngine with ID 'junit-platform-suite' failed to discover tests`.

## 3. Directory Structure

```
DemoBlaze/
├── pom.xml
└── src/test/
    ├── java/com/sparta/DemoBlaze/
    │   ├── pages/                        Page objects (locators and page actions)
    │   │   ├── AboutPage.java            About us modal
    │   │   ├── CartPage.java             cart.html
    │   │   ├── ContactPage.java          Contact modal
    │   │   ├── HomePage.java             index.html
    │   │   ├── LoginPage.java            Log in modal
    │   │   ├── PlaceOrderPage.java       Place order modal (cart page)
    │   │   ├── ProductPage.java          prod.html?idp_=<id>
    │   │   └── SignUpPage.java           Sign up modal
    │   ├── runners/
    │   │   └── DemoBlazeTestRunner.java
    │   └── steps/                        Step definitions and hooks
    │       ├── AboutStepDefs.java
    │       ├── CartStepDefs.java
    │       ├── ContactStepDefs.java
    │       ├── HomeStepDefs.java
    │       ├── Hooks.java
    │       ├── LoginStepDefs.java
    │       ├── PlaceOrderStepDefs.java
    │       ├── ProductStepDefs.java
    │       └── SignUpStepDefs.java
    └── resources/
        ├── features/
        │   ├── About/about.feature
        │   ├── Cart/cart.feature
        │   ├── Contact/contact.feature
        │   ├── Home/home.feature
        │   ├── Login/login.feature
        │   ├── PlaceOrder/placeOrder.feature
        │   ├── Product/product.feature
        │   └── SignUp/signUp.feature
        ├── cucumber.properties
        ├── junit-platform.properties
        └── serenity.properties
```

DemoBlaze's Log in, Sign up, Contact, About us and Place order screens are modals rather than separate URLs, so their page objects have no `@DefaultUrl`; open them from the navbar (or the cart page) first.

The folder structure under `features/` becomes the requirements tree in the Serenity report, so keep one folder per area of the application.

## 4. Configuration Files

| File | Used by | Purpose |
|---|---|---|
| `junit-platform.properties` | Maven and the runner class | Sets the step definition package (`cucumber.glue=com.sparta.DemoBlaze.steps`) and the Serenity reporter plugin |
| `cucumber.properties` | Running a `.feature` file directly from IntelliJ | Same settings as above, for IntelliJ's Cucumber launcher, which does not read `junit-platform.properties` |
| `serenity.properties` | Serenity | Browser (Chrome, headless), timeouts, screenshot policy, browser restart per scenario, report title |

Key `serenity.properties` settings:

- `webdriver.autodownload=true`: downloads the ChromeDriver matching the installed Chrome. No driver file is stored in the repository.
- `serenity.restart.browser.for.each=scenario`: starts a fresh browser for each scenario.
- `serenity.take.screenshots=AFTER_EACH_STEP`: a screenshot is taken after every Gherkin step and shown in the report.
- To watch tests run in a visible browser, remove `--headless` from `chrome.switches`.

## 5. Framework Setup and Test Execution

### Prerequisites

Before running the framework, ensure you have the following installed on your machine:

- Java Development Kit (JDK 21)
- Apache Maven (3.8 or higher)
- Google Chrome browser (any current version; the matching driver is downloaded automatically)

### Installation

Clone the repository to your local machine:

```
git clone <your DemoBlaze repository URL>
cd DemoBlaze
```

Switch to the team integration branch:

```
git checkout dev
```

Download and verify Maven dependencies:

```
mvn clean install -DskipTests
```

### Running Tests

Run all tests via command line (Maven):

```
mvn clean verify
```

Run only the scenarios with a given tag:

```
mvn clean verify -Dcucumber.filter.tags="@Cart"
```

Tags can be combined, for example `"@Login and @SadPath"` or `"@smoke and not @ignore"`.

Tag conventions (tags are case-sensitive):

| Tag | Where | Meaning |
|---|---|---|
| `@Home`, `@Login`, `@SignUp`, `@Product`, `@Cart`, `@PlaceOrder`, `@Contact`, `@About` | Once, above `Feature:` | The area of the app; applies to every scenario in the file |
| `@HappyPath` / `@SadPath` | Every scenario (or Examples table) | Expected behaviour vs. invalid input or error handling |
| `@smoke` | One or two core scenarios per feature | Run on every change to `dev` |
| `@ignore` | Any scenario or feature | Excluded from `main` runs |

Run via IntelliJ IDEA:

1. Open the project in IntelliJ IDEA.
2. In the project explorer, navigate to `src/test/java/com/sparta/DemoBlaze/runners/DemoBlazeTestRunner.java`.
3. Right-click `DemoBlazeTestRunner` and select Run 'DemoBlazeTestRunner' (or click the green play icon next to the class name).

Run an individual feature file: right-click any `.feature` file (for example `src/test/resources/features/Home/home.feature`) and select Run 'Feature: ...'.

Note: running from IntelliJ executes the tests but does not rebuild the HTML report. Run `mvn serenity:aggregate` afterwards, or use `mvn clean verify` for a full run with a report.

### Viewing Test Reports

Serenity compiles an interactive HTML report after each Maven run.

To view the report:

1. Locate the file generated at `target/site/serenity/index.html`.
2. Right-click `index.html` in IntelliJ and select Open In > Browser (or double-click the file in File Explorer).

The report displays overall pass/fail status, results by feature and tag, execution duration, individual step results, and a screenshot for each step.

The report is generated even when tests fail. The build is marked as failed afterwards by the `serenity:check` goal, so a red build still produces a full report.

To share the report, zip the whole `target/site/serenity` folder. `index.html` on its own will not display correctly, as it links to the other files in that folder.

## 6. Continuous Integration

Tests run automatically on GitHub Actions using the workflow in `.github/workflows/demoblaze-web-tests.yml`.

### When tests run, and which ones

Which scenarios run depends on the branch the change is going into, whether it arrives by pull request or by a direct push or merge:

| Target branch | Triggered by | Scenarios run |
|---|---|---|
| `dev` | Pull request into `dev`, or push/merge to `dev` | Only scenarios tagged `@smoke` |
| `main` | Pull request into `main`, or push/merge to `main` | All scenarios except those tagged `@ignore` |

Tests can also be started manually from the Actions tab with the Run workflow button. Manual runs follow the rule for the branch selected in the dropdown.

Tagging conventions:

- Tag one or two key scenarios in each feature `@smoke`. Tags are case-sensitive, so `@Smoke` is not picked up.
- Tag a scenario, or a whole feature file, `@ignore` to exclude it from `main` runs (for example, work in progress or a test blocked by a known defect).
- See the full tag conventions table under Running Tests.

### How the workflow works

The workflow has one job, `DemoBlaze Web Tests`, which runs on a fresh Ubuntu machine provided by GitHub. Each run follows the same sequence.

**1. Trigger.** The `on:` section starts the workflow for pull requests and pushes targeting `main` or `dev`, and for manual runs (`workflow_dispatch`).

**2. Choose the tests.** Before any steps run, the job sets one environment variable, `TEST_TAGS`:

```yaml
TEST_TAGS: ${{ (github.base_ref || github.ref_name) == 'main' && 'not @ignore' || '@smoke' }}
```

- `github.base_ref` is the target branch of a pull request. It is empty for pushes and manual runs, so the expression falls back to `github.ref_name`, the branch that was pushed to or selected.
- If that branch is `main`, `TEST_TAGS` becomes `not @ignore`. For any other branch, including `dev`, it becomes `@smoke`.

**3. Steps.**

| Step | What it does |
|---|---|
| Check out code | Downloads the repository at the commit being tested (for a pull request, the result of merging it into the target branch) |
| Set up JDK 21 | Installs Java 21 (Temurin) and caches Maven dependencies, so later runs skip most downloads |
| Run tests | Runs `mvn -B clean test -Dcucumber.filter.tags="$TEST_TAGS"`. The step name shows which tags were used |
| Build Serenity report | Runs `mvn -B serenity:aggregate` to turn the test results into the HTML report |
| Add results to the run summary | Writes the tags used and the pass/fail totals (from `summary.txt`) to the run's Summary page |
| Upload Serenity report | Uploads `target/site/serenity` as the `serenity-report` artifact |

The last three steps have `if: always()`, so they run even if an earlier step fails. A report and summary are produced whenever there are any results to report.

**4. Pass or fail.** The workflow uses `mvn test` rather than `mvn verify` on purpose. `pom.xml` sets `testFailureIgnore` to `true`, and `mvn test` stops before the `serenity:check` goal, which would otherwise fail the build when any test fails.

### Pass and fail status

- **Environment**: Ubuntu runner, JDK 21 (Temurin), headless Chrome. The matching ChromeDriver is downloaded automatically by WebDriverManager.
- A failing test does **not** turn the workflow run red. Test results are recorded in the report instead, so a green run means the suite ran and a report was produced. A red run means something stopped the tests from running at all, such as a compile error or a missing dependency.

To reproduce a CI run locally:

```
mvn clean test -Dcucumber.filter.tags="@smoke"
mvn clean test -Dcucumber.filter.tags="not @ignore"
mvn serenity:aggregate
```

The first command matches a `dev` run and the second a `main` run; follow either with `serenity:aggregate` to build the report.

### Changing the workflow

- **Run different tests on a branch**: edit the `TEST_TAGS` expression. For example, `'@smoke or @Login'` for `dev` adds all login scenarios to smoke runs.
- **Add a branch**: add it to both `branches` lists under `on:`. It will run `@smoke` unless the `TEST_TAGS` expression is changed to treat it like `main`.
- **Fail the run when tests fail**: change the Run tests command to `mvn -B clean verify` (keeping the tag filter). The `serenity:check` goal will then mark the run as failed, which allows branch protection to block merges with failing tests.

### Viewing the latest test report

Every run uploads the Serenity report as a downloadable artifact, including runs where tests failed.

1. Open the repository on GitHub and select the **Actions** tab.
2. Select **DemoBlaze Web Tests** in the left-hand list of workflows.
3. Open the most recent run at the top of the list. To see the latest full regression results, use the **Branch** filter to pick `main`; for the latest smoke results, pick `dev`.
4. The run's **Summary** page shows the tags that were run and the pass/fail totals, without downloading anything.
5. Scroll down to **Artifacts** and select **serenity-report** to download it as a zip file.
6. Unzip the file and open `index.html` in a browser. Keep all the unzipped files together, as `index.html` links to the rest of the folder.

Artifacts are kept for 90 days, after which they are deleted by GitHub. To keep a report for longer, download it and store it elsewhere.

## 7. What Was Tested

The test suite validates core user journeys across the application, covering both happy and sad paths.

### Home page (home.feature)

- Smoke check: the home page opens and its title is `STORE`.
- TODO

### Log in and Sign up (login.feature, signUp.feature)

- TODO

### Products and Cart (product.feature, cart.feature)

- TODO

### Place Order (placeOrder.feature)

- TODO

### Contact and About us (contact.feature, about.feature)

- TODO

## 8. Test Data and State

- TODO: test accounts used, and any data the tests create (new sign-ups, items left in the cart).
- `Hooks.java` clears cookies, localStorage and sessionStorage after every scenario. This is required because Serenity treats a Scenario Outline as one test and does not restart the browser between its example rows; without the hook, later rows start already logged in.

## 9. Test Metrics

| Metric | Details |
|---|---|
| Test levels | UI End-to-End, Integration |
| Automation tooling | Serenity BDD, Cucumber, Selenium |
| Total scenarios automated | TODO |
| Pass rate | TODO |
| Execution environment | Google Chrome (headless locally and on GitHub Actions) |
| Total execution time | TODO |

### Key Defects Logged

| ID | Summary | Severity | Status |
|---|---|---|---|
| | | | |

## 10. Team Collaboration and Branching Strategy

Team size: TODO

Git workflow:

- `main`: stable release branch.
- `dev`: integration branch for sprint deliverables.
- `feature/*`: independent branches for each user story, merged via reviewed pull requests.

Team conventions:

- **Shared steps live in one place.** A step such as logging in must be defined in a single step class (`LoginStepDefs`) and reused by other features. Two methods matching the same step text cause a `DuplicateStepDefinitionException` and no scenarios run.
- **Check `pom.xml` changes in pull requests.** Removed or changed dependencies have broken test discovery for the whole suite.
- **Run the full suite after pulling** (`mvn clean verify`) before pushing new work.

## 11. Troubleshooting

| Symptom | Cause | Fix |
|---|---|---|
| `TestEngine with ID 'junit-platform-suite' failed to discover tests` | Cucumber engine missing, or a Gherkin syntax or merge-conflict error in a feature file | Check `target/surefire-reports/*.dump` for the real cause; restore `cucumber-junit-platform-engine` in `pom.xml` |
| `DuplicateStepDefinitionException` | Two step methods match the same Gherkin text | Keep one definition and delete the other |
| `This version of ChromeDriver only supports Chrome version 114` | Outdated WebDriverManager in use | Declare `webdrivermanager` 5.8.0 in `pom.xml`; delete `resolution.properties` from `%USERPROFILE%\.cache\selenium` |
| Scenario Outline rows missing from the report | JUnit 4 classes not on the classpath | Add `junit` 4.13.2 (test scope) |
| Serenity report is empty or out of date | Report not regenerated, or config files missing from `src/test/resources` | Run `mvn clean verify`; check the three properties files are present |
| Later example rows fail to find the login form | Session carried over between outline rows | Make sure `Hooks.java` is in the steps package |
| `StaleElementReferenceException` | Page re-rendered after an action, invalidating elements found earlier | Stop looping after a click; re-find elements through the page object |
| `UnexpectedAlertOpenException` / `UnhandledAlertException` | DemoBlaze shows a browser alert (for example after Add to cart, Sign up, or a failed log in) and the next step ran while it was open | Wait for the alert and accept it in the page object: `getAlert()` / `getDriver().switchTo().alert().accept()` |
