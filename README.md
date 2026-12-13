# Selenium with Java

Selenium WebDriver and TestNG browser tests for a fictional book catalog. The test starts a small local website and checks that Chrome displays the catalog after a visitor selects **Browse books**.

## Run the test

Install JDK 21, Maven, and Google Chrome. From this directory, run:

```sh
mvn test
```

Chrome runs headlessly. Selenium Manager resolves ChromeDriver on the first run. To use a ChromeDriver server already running on the same machine, run `mvn "-Dselenium.remote.url=http://127.0.0.1:9515" test`. The server must be local because the catalog binds to loopback. Test reports are in `target/surefire-reports`.

To attach to a dedicated Chrome test instance with remote debugging enabled, also pass `-Dselenium.chrome.debuggerAddress=127.0.0.1:9229`. Use a separate test profile for that instance.
