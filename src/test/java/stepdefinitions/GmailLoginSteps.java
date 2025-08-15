package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.Before;
import io.cucumber.java.After;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.testng.Assert;

import pages.LoginPage;
import pages.HomePage;

import java.time.Duration;

public class GmailLoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Initialize pages that you already implemented
        loginPage = new LoginPage(driver);
        homePage  = new HomePage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("I open the Gmail login page")
    public void i_open_the_gmail_login_page() {
        driver.get("https://mail.google.com/");
    }

    @When("I enter email {string} and continue")
    public void i_enter_email_and_continue(String email) {
        loginPage.enterEmail(email);
        loginPage.clickNextAfterEmail();
    }

    @When("I enter password {string} and submit")
    public void i_enter_password_and_submit(String password) {
        loginPage.enterPassword(password);
        loginPage.clickNextAfterPassword();
    }

    @Then("I should see the Gmail inbox")
    public void i_should_see_the_gmail_inbox() {
        Assert.assertTrue(
                homePage.isComposeButtonDisplayed(),
                "Expected Gmail inbox (Compose button) to be visible after login."
        );
    }
}