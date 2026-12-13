package web.pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class CatalogPage {
    private static final By BROWSE = By.cssSelector("[data-testid='browse-books']");
    private static final By BOOKS = By.cssSelector("#book-list li");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public CatalogPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void open(String baseUrl) {
        driver.get(baseUrl + "/catalog");
    }

    public void browseBooks() {
        wait.until(ExpectedConditions.elementToBeClickable(BROWSE)).click();
    }

    public List<String> bookTitles() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(BOOKS))
                .stream()
                .map(WebElement::getText)
                .toList();
    }
}
