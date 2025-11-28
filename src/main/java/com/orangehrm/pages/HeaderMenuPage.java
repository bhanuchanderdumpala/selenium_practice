package com.orangehrm.pages;

import com.orangehrm.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HeaderMenuPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By profileMenu = By.cssSelector(".oxd-userdropdown-name");
    private By logoutMenuItem = By.xpath("//a[text()='Logout']");
    private By loginHeading = By.xpath("//h5[text()='Login']");

    public HeaderMenuPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openProfileMenu() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(profileMenu));
        el.click();
        WaitUtil.shortPause();
    }

    public void clickLogout() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(logoutMenuItem));
        el.click();
        WaitUtil.shortPause();
    }

    public boolean isOnLoginPageAfterLogout() {
        try {
            WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(loginHeading));
            return el.isDisplayed();
        } catch (Exception e) {
            return driver.getCurrentUrl().contains("auth/login");
        }
    }
}
