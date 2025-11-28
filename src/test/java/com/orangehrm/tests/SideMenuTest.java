package com.orangehrm.tests;

import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SideMenuTest {
    private WebDriver driver;
    private WebDriverWait wait;
    private final String loginUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        // Ensure the chromedriver binary is available. You can override with -Dwebdriver.chrome.driver=path
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        // Visible browser by default; pass -Dheadless=true to run headless
        if ("true".equalsIgnoreCase(System.getProperty("headless"))) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    @Test(description = "Verify left side navigation menu items and order on Dashboard")
    public void verifySideMenuOrder() {
        // Arrange: open login page and login
        driver.get(loginUrl);
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboard = loginPage.loginAs("Admin", "admin123");

        // Wait until Dashboard header is visible (robust check before reading menu)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));

        // Expected menu items in exact order
        List<String> expected = Arrays.asList(
                "Admin",
                "PIM",
                "Leave",
                "Time",
                "Recruitment",
                "My Info",
                "Performance",
                "Dashboard",
                "Directory",
                "Maintenance",
                "Claim",
                "Buzz"
        );

        // Act: collect sidebar menu texts
        List<String> actual = getSidebarMenuTexts();

        // Assert: exact match (order and content)
        String message = "Side menu items do not match expected order or text.\nExpected: " + expected + "\nActual: " + actual;
        Assert.assertEquals(actual, expected, message);
    }

    /**
     * Collect visible sidebar menu item texts using a robust locator.
     * This method waits for the sidebar to be present and then collects visible labels.
     */
    private List<String> getSidebarMenuTexts() {
        // Robust XPath: find sidebar navigation spans under any aside/nav container
        String sidebarXpath = "//aside//nav//a//span[normalize-space()] | //nav//ul//li//a//span[normalize-space()]";

        // Wait until at least one menu item is visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(sidebarXpath)));

        List<String> texts = new ArrayList<>();
        List<org.openqa.selenium.WebElement> elems = driver.findElements(By.xpath(sidebarXpath));

        // Filter visible elements and collect their trimmed text
        texts = elems.stream()
                .filter(org.openqa.selenium.WebElement::isDisplayed)
                .map(e -> e.getText().trim())
                .filter(t -> !t.isEmpty())
                .collect(Collectors.toList());

        return texts;
    }
}

