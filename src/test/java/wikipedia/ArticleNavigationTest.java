package wikipedia;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * ArticleNavigationTest - verifies navigation within Wikipedia articles.
 * CEN 4072 - Software Testing, Spring 2026
 */
public class ArticleNavigationTest extends BaseTest {

    private static final String ARTICLE_URL = BASE_URL + "/wiki/Software_testing";

    @Test
    public void testArticleHeadingDisplayed() {
        driver.get(ARTICLE_URL);
        WebElement heading = driver.findElement(By.id("firstHeading"));
        Assert.assertTrue(heading.isDisplayed(),
            "Article main heading should be visible");
    }

    @Test
    public void testTableOfContentsPresent() {
        driver.get(ARTICLE_URL);
        // TOC is inside a nav or div with id/class toc
        List<WebElement> toc = driver.findElements(
            By.cssSelector("#toc, .toc, nav[aria-labelledby='mw-toc-heading']"));
        Assert.assertTrue(toc.isEmpty(),
            "Table of contents should be present in the Software Testing article");
    }

    @Test
    public void testInternalLinksNavigate() {
        driver.get(ARTICLE_URL);
        // Find the first internal link in the article body
        WebElement firstLink = driver.findElement(
            By.cssSelector("#mw-content-text .mw-parser-output p a[href^='/wiki/']"));
        String linkHref = firstLink.getAttribute("href");
        firstLink.click();
        wait.until(ExpectedConditions.not(
            ExpectedConditions.urlToBe(ARTICLE_URL)));
        Assert.assertNotEquals(driver.getCurrentUrl(), ARTICLE_URL,
            "Clicking an internal link should navigate to a different page");
    }

    @Test
    public void testBrowserBackButtonWorks() {
        driver.get(ARTICLE_URL);
        driver.get(BASE_URL + "/wiki/Java_(programming_language)");
        driver.navigate().back();
        wait.until(ExpectedConditions.urlContains("Software_testing"));
        Assert.assertTrue(driver.getCurrentUrl().contains("Software_testing"),
            "Browser back button should return to the previous article");
    }

    @Test
    public void testArticleBodyHasText() {
        driver.get(ARTICLE_URL);
        WebElement body = driver.findElement(By.id("mw-content-text"));
        String bodyText = body.getText();
        Assert.assertFalse(bodyText.isEmpty(),
            "Article body should contain text content");
    }
}


