package com.orangehrm.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

public class BaseTest {
    protected static WebDriver driver;
    protected WebDriverWait wait;
    protected final String baseUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        try {
            // If the user provided a local chromedriver path via -Dwebdriver.chrome.driver, WebDriver will pick it up automatically.
            // Otherwise let WebDriverManager resolve and download the proper driver.
            String localDriver = System.getProperty("webdriver.chrome.driver");
            if (localDriver != null && !localDriver.trim().isEmpty()) {
                System.out.println("Using local chromedriver from webdriver.chrome.driver: " + localDriver);
            } else {
                WebDriverManager.chromedriver().setup();
            }

            ChromeOptions options = new ChromeOptions();
            // Default behavior: open a visible Chrome browser for users to see the tests running.
            // To run headless use -Dheadless=true
            if ("true".equalsIgnoreCase(System.getProperty("headless"))) {
                options.addArguments("--headless=new");
            }

            driver = new ChromeDriver(options);
            driver.manage().window().maximize();
            // Prefer explicit waits; set implicit wait to 0
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Open base URL
            driver.get(baseUrl);
        } catch (org.openqa.selenium.SessionNotCreatedException ex) {
            String msg = "Failed to start ChromeDriver session: " + ex.getMessage() +
                    "\nMake sure the chromedriver binary matches your installed Chrome. " +
                    "You can pass -Dwebdriver.chrome.driver='C:\\path\\chromedriver.exe' to use a local driver.";
            System.err.println(msg);
            throw ex;
        }
    }

    protected WebDriver getDriver() {
        return driver;
    }

    protected WebDriverWait getWait() {
        return wait;
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
