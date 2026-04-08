package wikipedia;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * LoginPageTest - verifies Wikipedia login page UI and validation.
 * CEN 4072 - Software Testing, Spring 2026
 * Note: Does NOT use real credentials; tests form behavior and UI only.
 */
public class LoginPageTest extends BaseTest {

    private static final String LOGIN_URL = BASE_URL + "/w/index.php?title=Special:UserLogin";

    @Test
    public void testLoginPageLoads() {
        driver.get(LOGIN_URL);
        wait.until(ExpectedConditions.titleContains("Log in"));
        Assert.assertTrue(driver.getTitle().contains("Log in"),
            "Login page title should contain 'Log in'");
    }

    @Test
    public void testUsernameFieldPresent() {
        driver.get(LOGIN_URL);
        WebElement usernameField = driver.findElement(By.id("wpName1"));
        Assert.assertTrue(usernameField.isDisplayed(),
            "Username input field should be visible on the login page");
    }

    @Test
    public void testPasswordFieldPresent() {
        driver.get(LOGIN_URL);
        WebElement passwordField = driver.findElement(By.id("wpPassword1"));
        Assert.assertTrue(passwordField.isDisplayed(),
            "Password input field should be visible on the login page");
    }

    @Test
    public void testLoginButtonPresent() {
        driver.get(LOGIN_URL);
        WebElement loginButton = driver.findElement(By.id("wpLoginAttempt"));
        Assert.assertTrue(loginButton.isDisplayed(),
            "Login button should be visible on the login page");
    }

    @Test
    public void testInvalidLoginShowsError() {
        driver.get(LOGIN_URL);
        driver.findElement(By.id("wpName1")).sendKeys("fakeuser12345xyz");
        driver.findElement(By.id("wpPassword1")).sendKeys("wrongpassword999");
        driver.findElement(By.id("wpLoginAttempt")).click();

        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.cssSelector(".mw-message-box-error, .error, #mw-content-text .cdx-message--error")));
        WebElement errorMsg = driver.findElement(
            By.cssSelector(".mw-message-box-error, .error, #mw-content-text .cdx-message--error"));
        Assert.assertTrue(errorMsg.isDisplayed(),
            "An error message should appear after invalid login attempt");
    }

    @Test
    public void testCreateAccountLinkPresent() {
        driver.get(LOGIN_URL);
        WebElement createLink = driver.findElement(
            By.cssSelector("a[href*='CreateAccount'], a[title*='Create']"));
        Assert.assertNotNull(createLink,
            "A 'Create account' link should be present on the login page");
    }
}
