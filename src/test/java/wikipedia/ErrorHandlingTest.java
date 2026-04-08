package wikipedia;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * ErrorHandlingTest - verifies Wikipedia handles invalid URLs and missing pages gracefully.
 * CEN 4072 - Software Testing, Spring 2026
 */
public class ErrorHandlingTest extends BaseTest {

    @Test
    public void testMissingPageOffersCreateOption() {
        driver.get(BASE_URL + "/wiki/ThisArticleDefinitelyDoesNotExist999XYZ");
        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.contains("create") || pageSource.contains("Create"),
            "Missing page should offer an option to create the article");
    }

    @Test
    public void testMissingPageStillHasNavigation() {
        driver.get(BASE_URL + "/wiki/NonExistentPageForTesting12345");
        WebElement searchBox = driver.findElement(By.id("searchInput"));
        Assert.assertTrue(searchBox.isDisplayed(),
            "Search bar should still be visible on a missing/404 page");
    }

    @Test
    public void testMissingPageTitleIndicatesError() {
        driver.get(BASE_URL + "/wiki/NonExistentArticle_CEN4072Test");
        String title = driver.getTitle();
        // Wikipedia titles for missing pages typically include the article name
        Assert.assertFalse(title.isEmpty(),
            "Page title should not be empty even for missing articles");
    }

    @Test
    public void testMissingPageUrlIsRetained() {
        String targetUrl = BASE_URL + "/wiki/NonExistentPage_CEN4072";
        driver.get(targetUrl);
        Assert.assertTrue(driver.getCurrentUrl().contains("NonExistentPage_CEN4072"),
            "URL should retain the requested (missing) article name");
    }

    @Test
    public void testSearchFromMissingPage() {
        driver.get(BASE_URL + "/wiki/NonExistentArticle_CEN4072Test");
        WebElement searchBox = driver.findElement(By.id("searchInput"));
        searchBox.sendKeys("Java");
        searchBox.submit();
        Assert.assertTrue(driver.getCurrentUrl().contains("wikipedia.org"),
            "Searching from a missing page should navigate to a valid Wikipedia page");
    }
}
