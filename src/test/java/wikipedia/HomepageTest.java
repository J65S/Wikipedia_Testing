package wikipedia;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * HomepageTest - verifies Wikipedia homepage loads correctly.
 * CEN 4072 - Software Testing, Spring 2026
 */
public class HomepageTest extends BaseTest {

    @Test
    public void testHomepageTitle() {
        driver.get(BASE_URL);
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Wikipedia"),
            "Page title should contain 'Wikipedia', but was: " + title);
    }

    @Test
    public void testHomepageLogoPresent() {
        driver.get(BASE_URL);
        WebElement logo = driver.findElement(By.cssSelector(".mw-logo"));
        Assert.assertTrue(logo.isDisplayed(), "Wikipedia logo should be visible on homepage");
    }

    @Test
    public void testHomepageSearchBarPresent() {
        driver.get(BASE_URL);
        WebElement searchBar = driver.findElement(By.id("searchInput"));
        Assert.assertTrue(searchBar.isDisplayed(), "Search bar should be visible on homepage");
    }

    @Test
    public void testHomepageMainPageLinkPresent() {
        driver.get(BASE_URL);
        WebElement mainPageLink = driver.findElement(By.linkText("Main Page"));
        Assert.assertNotNull(mainPageLink, "'Main Page' link should be present in the sidebar");
    }

    @Test
    public void testHomepageUrl() {
        driver.get(BASE_URL + "/wiki/Main_Page");
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("wikipedia.org"),
            "URL should contain 'wikipedia.org'");
    }

    @Test
    public void testFeaturedArticleSectionPresent() {
        driver.get(BASE_URL + "/wiki/Main_Page");
        WebElement featuredArticle = driver.findElement(By.id("mp-tfa"));
        Assert.assertTrue(featuredArticle.isDisplayed(),
            "Today's Featured Article section should be present on the Main Page");
    }
}
