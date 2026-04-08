[README.md](https://github.com/user-attachments/files/26581174/README.md)
# Target.com Selenium Test Suite
## CEN 4072 Software Testing — Spring 2026 Final Project

**System Under Test:** https://www.target.com  
**Testing Areas:** Login/Sign-in · Search & Product Browsing · Add to Cart / Cart Management  
**Team Members:** Student A · Student B  

---

## Project Structure

```
target-tests/
├── pom.xml                          # Maven build & dependencies
├── testng.xml                       # Integration suite (all 8 test classes)
└── src/test/java/com/target/tests/
    ├── base/
    │   └── BaseTest.java            # Shared WebDriver setup/teardown
    ├── pages/                       # Page Object Model classes
    │   ├── HomePage.java
    │   ├── LoginPage.java
    │   ├── SearchResultsPage.java
    │   ├── ProductPage.java
    │   └── CartPage.java
    └── unit/                        # 8 Unit Test Classes
        ├── HomePageTest.java        # TC-HP-01 to TC-HP-06
        ├── LoginPageUITest.java     # TC-LP-01 to TC-LP-06
        ├── LoginNavigationTest.java # TC-LN-01 to TC-LN-06
        ├── SearchFunctionalityTest  # TC-SF-01 to TC-SF-06
        ├── SearchEdgeCaseTest.java  # TC-SE-01 to TC-SE-06
        ├── ProductPageTest.java     # TC-PP-01 to TC-PP-06
        ├── AddToCartTest.java       # TC-AC-01 to TC-AC-06
        └── CartManagementTest.java  # TC-CM-01 to TC-CM-06
```

---

## Prerequisites

| Tool        | Version   | Notes                                  |
|-------------|-----------|----------------------------------------|
| Java JDK    | 11+       | Set JAVA_HOME                          |
| Maven       | 3.8+      | mvn must be on PATH                    |
| Google Chrome | Latest  | WebDriverManager auto-downloads driver |

---

## Running the Tests

### Run full suite via testng.xml
```bash
mvn clean test
```

### Run a single test class
```bash
mvn -Dtest=SearchFunctionalityTest test
```

### Run a single test method
```bash
mvn -Dtest=HomePageTest#testHomepageLoads test
```

---

## Test Report

After running, TestNG HTML reports are generated at:
```
target/surefire-reports/index.html
```

---

## Automation Constraints & Mitigations

| Constraint       | Description                                    | Mitigation                                     |
|-----------------|------------------------------------------------|------------------------------------------------|
| Bot Detection   | Target uses bot-detection on some pages        | ChromeOptions disables automation flags        |
| Dynamic Elements | Product listings change frequently             | CSS selectors use `data-test` attributes       |
| Pop-ups/Modals  | Age gate, zip code, cookie banners may appear  | `dismissModalIfPresent()` in BaseTest/HomePage |
| Cart State      | Cart persists across sessions if logged in     | All tests use a fresh ChromeDriver session     |
| CAPTCHA         | Login may trigger CAPTCHA for automation       | Tests avoid actual credential submission       |

---

## Test Coverage Summary

| Area                  | Test Classes                          | Methods |
|-----------------------|---------------------------------------|---------|
| Homepage              | HomePageTest                          | 6       |
| Login UI              | LoginPageUITest                       | 6       |
| Login Navigation      | LoginNavigationTest                   | 6       |
| Search (core)         | SearchFunctionalityTest               | 6       |
| Search (edge cases)   | SearchEdgeCaseTest                    | 6       |
| Product Detail Page   | ProductPageTest                       | 6       |
| Add to Cart           | AddToCartTest                         | 6       |
| Cart Management       | CartManagementTest                    | 6       |
| **TOTAL**             | **8 classes**                         | **48**  |
