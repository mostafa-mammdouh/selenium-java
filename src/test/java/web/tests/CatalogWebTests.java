package web.tests;

import core.fixtures.CatalogServer;
import java.io.IOException;
import java.net.URI;
import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;
import web.pages.CatalogPage;
import static org.testng.Assert.assertEquals;

public final class CatalogWebTests {
    @Test
    public void showsBookTitlesAfterBrowsing() throws IOException {
        try (CatalogServer server = new CatalogServer()) {
            ChromeOptions options = new ChromeOptions().addArguments("--headless");
            String debuggerAddress = System.getProperty("selenium.chrome.debuggerAddress");
            if (debuggerAddress != null && !debuggerAddress.isBlank()) {
                options.setExperimentalOption("debuggerAddress", debuggerAddress);
            }
            String remoteUrl = System.getProperty("selenium.remote.url");
            WebDriver driver = remoteUrl == null || remoteUrl.isBlank()
                    ? new ChromeDriver(options)
                    : new RemoteWebDriver(URI.create(remoteUrl).toURL(), options);
            try {
                CatalogPage catalog = new CatalogPage(driver);
                catalog.open(server.baseUrl());
                catalog.browseBooks();

                assertEquals(catalog.bookTitles(), List.of("Moonlight Atlas", "River of Paper"));
            } finally {
                driver.quit();
            }
        }
    }
}
