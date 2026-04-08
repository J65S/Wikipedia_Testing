package wikipedia;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * ArticleContentTest - verifies article content elements like images, categories, and edit links.
 * CEN 4072 - Software Testing, Spring 2026
 */
public class ArticleContentTest extends BaseTest {

    private static final String ARTICLE_URL = BASE_URL + "/wiki/Java_(programming_language)";

    @Test
    public void testArticleHasImages() {
        driver.get(ARTICLE_URL);
        List<WebElement> images = driver.findElements(
            By.cssSelector("#mw-content-text img"));
        Assert.assertFalse(images.isEmpty(),
            "Java article should contain at least one image");
    }

    @Test
    public void testInfoboxPresent() {
        driver.get(ARTICLE_URL);
        List<WebElement> infobox = driver.findElements(
            By.cssSelector(".infobox, .vevent, table.infobox"));
        Assert.assertFalse(infobox.isEmpty(),
            "Java article should have an infobox table");
    }

    @Test
    public void testCategoriesSectionPresent() {
        driver.get(ARTICLE_URL);
        WebElement categories = driver.findElement(
            By.cssSelector("#mw-normal-catlinks, .catlinks"));
        Assert.assertTrue(categories.isDisplayed(),
            "Article should have a categories section at the bottom");
    }

    @Test
    public void testEditLinkPresent() {
        driver.get(ARTICLE_URL);
        List<WebElement> editLinks = driver.findElements(
            By.cssSelector("a[href*='action=edit'], .mw-editsection a"));
        Assert.assertFalse(editLinks.isEmpty(),
            "Article should have at least one edit link (section or page-level)");
    }

    @Test
    public void testArticleHasParagraphs() {
        driver.get(ARTICLE_URL);
        List<WebElement> paragraphs = driver.findElements(
            By.cssSelector("#mw-content-text .mw-parser-output > p"));
        Assert.assertTrue(paragraphs.size() >= 3,
            "Java article should have multiple paragraphs of text");
    }

    @Test
    public void testExternalLinksSection() {
        driver.get(ARTICLE_URL);
        String pageSource = driver.getPageSource();
        Assert.assertTrue(
            pageSource.contains("External links") || pageSource.contains("external-links"),
            "Article should contain an 'External links' section");
    }

    @Test
    public void testArticleLastModifiedDatePresent() {
        driver.get(ARTICLE_URL);
        List<WebElement> footer = driver.findElements(
            By.cssSelector("#footer-info-lastmod, .lastmod"));
        Assert.assertFalse(footer.isEmpty(),
            "Article footer should show the last modified date");
    }
}
