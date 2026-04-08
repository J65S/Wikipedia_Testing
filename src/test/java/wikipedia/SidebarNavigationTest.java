package wikipedia;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * SidebarNavigationTest - verifies Wikipedia sidebar links and navigation portlets.
 * CEN 4072 - Software Testing, Spring 2026
 */
public class SidebarNavigationTest extends BaseTest {

    @Test
    public void testSidebarPresent() {
        driver.get(BASE_URL + "/wiki/Main_Page");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("mw-content-text")));
        List<WebElement> sidebar = driver.findElements(
            By.cssSelector("#mw-navigation, #vector-toc, nav.mw-portlet, #p-navigation"));
        Assert.assertFalse(sidebar.isEmpty(),
            "Sidebar / navigation portlet should be present on the page");
    }


    @Test
    public void testMainPageLinkNavigates() {
        driver.get(BASE_URL + "/wiki/Software_testing");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("firstHeading")));
        WebElement mainPageLink = driver.findElement(
            By.cssSelector("a[href='/wiki/Main_Page'], a[title='Visit the main page']"));
        // Scroll into view and click via JS to avoid interactability issues
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", mainPageLink);
        wait.until(ExpectedConditions.urlContains("Main_Page"));
        Assert.assertTrue(driver.getCurrentUrl().contains("Main_Page"),
            "Clicking 'Main Page' link should navigate to the Main Page");
    }

    @Test
    public void testContentsLinkPresent() {
        driver.get(BASE_URL + "/wiki/Main_Page");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("mw-content-text")));
        List<WebElement> contentsLinks = driver.findElements(
            By.cssSelector("a[href*='Contents'], a[href*='Portal'], a[href*='Wikipedia:Contents']"));
        Assert.assertFalse(contentsLinks.isEmpty(),
            "A 'Contents' or 'Portal' link should be present in the sidebar");
    }

    @Test
    public void testRandomArticleLinkPresent() {
        driver.get(BASE_URL + "/wiki/Main_Page");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("mw-content-text")));
        // Find random link anywhere in the page source — may be hidden in mobile menu
        List<WebElement> randomLinks = driver.findElements(
            By.cssSelector("a[href*='Special:Random']"));
        Assert.assertFalse(randomLinks.isEmpty(),
            "'Random article' link should be present on the page");
    }

    @Test
    public void testRandomArticleNavigatesToArticle() {
        driver.get(BASE_URL + "/wiki/Main_Page");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("mw-content-text")));
        // Use JS click to handle hidden/collapsed sidebar links
        List<WebElement> randomLinks = driver.findElements(
            By.cssSelector("a[href*='Special:Random']"));
        Assert.assertFalse(randomLinks.isEmpty(), "Random link must exist to click");
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", randomLinks.get(0));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("firstHeading")));
        Assert.assertTrue(driver.getCurrentUrl().contains("/wiki/"),
            "Random article link should navigate to a Wikipedia article");
    }
}
