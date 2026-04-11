[![OpenSSF Scorecard](https://api.scorecard.dev/projects/github.com/J65S/Wikipedia_Testing/badge)](https://scorecard.dev/viewer/?uri=github.com/J65S/Wikipedia_Testing)

[![OpenSSF Best Practices](https://www.bestpractices.dev/projects/12464/badge)](https://www.bestpractices.dev/projects/12464)
# Wikipedia Test Suite — CEN 4072 Software Testing, Spring 2026

## Project Overview
Selenium WebDriver + TestNG automation test suite targeting **Wikipedia (en.wikipedia.org)**.

## Prerequisites
- Java 11 or higher
- Maven 3.6+
- Google Chrome (latest)

> **Note:** WebDriverManager automatically downloads the correct ChromeDriver — no manual installation needed.

## Project Structure
```
wikipedia-tests/
├── pom.xml
└── src/
    └── test/
        ├── java/wikipedia/
        │   ├── BaseTest.java              (shared driver setup/teardown)
        │   ├── HomepageTest.java          (Unit Test 1 - 6 tests)
        │   ├── SearchTest.java            (Unit Test 2 - 6 tests)
        │   ├── ArticleNavigationTest.java (Unit Test 3 - 6 tests)
        │   ├── LanguageSwitchTest.java    (Unit Test 4 - 5 tests)
        │   ├── LoginPageTest.java         (Unit Test 5 - 6 tests)
        │   ├── ErrorHandlingTest.java     (Unit Test 6 - 6 tests)
        │   ├── SidebarNavigationTest.java (Unit Test 7 - 6 tests)
        │   └── ArticleContentTest.java    (Unit Test 8 - 7 tests)
        └── resources/
            └── testng.xml                 (Integration suite config)
```

## How to Run

### Run all tests (via testng.xml):
```bash
mvn test
```

### Run a single test class:
```bash
mvn test -Dtest=SearchTest
```

### Run with visible browser (remove headless):
Open `BaseTest.java` and comment out this line:
```java
// options.addArguments("--headless=new");
```

## Test Classes Summary

| Class | Area Tested | # Tests |
|-------|-------------|---------|
| HomepageTest | Homepage loads, logo, search bar, links | 6 |
| SearchTest | Search input, results, suggestions | 6 |
| ArticleNavigationTest | TOC, links, back button, references | 6 |
| LanguageSwitchTest | ES, FR, DE wikis, language links | 5 |
| LoginPageTest | Login form UI, validation, error handling | 6 |
| ErrorHandlingTest | 404 pages, missing article messages | 6 |
| SidebarNavigationTest | Sidebar links, random article, main page | 6 |
| ArticleContentTest | Images, infobox, categories, edit links | 7 |

**Total: 48 tests across 8 test classes**

## Automation Constraints Addressed
- **Cookie/donation banners**: Chrome launched with `--disable-notifications`; tests use robust CSS selectors
- **Dynamic elements** (search autocomplete): Handled with `WebDriverWait` + `ExpectedConditions`
- **Headless mode**: Configured for screen-record/CI environments; easily toggled off
- **Slow page loads**: Implicit waits + explicit waits applied throughout

## Generating TestNG Reports
After running `mvn test`, HTML reports are generated at:
```
target/surefire-reports/index.html
```


Update Readme

Update Readme 2
