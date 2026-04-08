package wikipedia;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * LanguageSwitchTest - verifies Wikipedia language switching functionality.
 * CEN 4072 - Software Testing, Spring 2026
 */
public class LanguageSwitchTest extends BaseTest {

    @Test
    public void testSpanishWikipediaLoads() {
        driver.get("https://es.wikipedia.org/wiki/Wikipedia:Portada");
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Wikipedia"),
            "Spanish Wikipedia main page should load with Wikipedia in title");
    }

    @Test
    public void testFrenchWikipediaLoads() {
        driver.get("https://fr.wikipedia.org/wiki/Wikip%C3%A9dia:Accueil_principal");
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Wikipedia") || title.contains("Wikipédia"),
            "French Wikipedia main page should load");
    }

    @Test
    public void testLanguageLinksPresentOnArticle() {
        driver.get(BASE_URL + "/wiki/Java_(programming_language)");
        // Language links are in the sidebar
        List<WebElement> langLinks = driver.findElements(
            By.cssSelector("#p-lang a, .interlanguage-link a, .mw-portlet-lang a"));
        Assert.assertFalse(langLinks.isEmpty(),
            "Article should have interlanguage links in the sidebar");
    }

    @Test
    public void testEnglishWikipediaUrlFormat() {
        driver.get(BASE_URL + "/wiki/Main_Page");
        Assert.assertTrue(driver.getCurrentUrl().contains("en.wikipedia.org"),
            "English Wikipedia URL should contain 'en.wikipedia.org'");
    }

    @Test
    public void testGermanWikipediaLoads() {
        driver.get("https://de.wikipedia.org");
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Wikipedia"),
            "German Wikipedia should load successfully");
    }
}
