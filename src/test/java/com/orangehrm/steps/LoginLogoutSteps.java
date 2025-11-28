package com.orangehrm.steps;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.HeaderMenuPage;
import com.orangehrm.pages.LoginPage;
import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginLogoutSteps extends BaseTest {
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private HeaderMenuPage headerMenuPage;

    @Given("I am on the OrangeHRM login page")
    public void i_am_on_the_orangehrm_login_page() {
        if (driver == null) {
            setUp();
        }
        driver.get(baseUrl);
        loginPage = new LoginPage(driver);
    }

    @When("I login with username {string} and password {string}")
    public void i_login_with_username_and_password(String username, String password) {
        loginPage = new LoginPage(driver);
        dashboardPage = loginPage.loginAs(username, password);
    }

    @Then("I should be navigated to the Dashboard page")
    public void i_should_be_navigated_to_the_dashboard_page() {
        dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isDashboardHeaderDisplayed(), "Dashboard header should be displayed");
    }

    @And("the Dashboard heading should be displayed")
    public void the_dashboard_heading_should_be_displayed() {
        dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isDashboardHeaderDisplayed(), "Dashboard heading not displayed");
    }

    @Given("I am logged into OrangeHRM with username {string} and password {string}")
    public void i_am_logged_into_orangehrm_with_username_and_password(String username, String password) {
        if (driver == null) {
            setUp();
        }
        loginPage = new LoginPage(driver);
        dashboardPage = loginPage.loginAs(username, password);
        Assert.assertTrue(dashboardPage.isDashboardHeaderDisplayed(), "Login failed - Dashboard not displayed");
    }

    @When("I click on the profile dropdown and choose Logout")
    public void i_click_on_the_profile_dropdown_and_choose_logout() {
        headerMenuPage = new HeaderMenuPage(driver);
        headerMenuPage.openProfileMenu();
        headerMenuPage.clickLogout();
    }

    @Then("I should be logged out and navigated back to the login page")
    public void i_should_be_logged_out_and_navigated_back_to_the_login_page() {
        headerMenuPage = new HeaderMenuPage(driver);
        Assert.assertTrue(headerMenuPage.isOnLoginPageAfterLogout(), "Not on login page after logout");
    }

    @And("I close the browser")
    public void i_close_the_browser() {
        tearDown();
    }

    @After
    public void afterScenario() {
        // Ensure driver is closed after each scenario
        if (driver != null) {
            tearDown();
        }
    }
}
