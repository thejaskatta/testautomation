package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.time.Duration;

public class LoginPage {
    WebDriver driver;

    // Locators
    By emailField = By.id("identifierId");
    By nextBtn = By.id("identifierNext");
    By passwordField = By.name("password");
    By passwordNextBtn = By.id("passwordNext");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        // Set implicit wait correctly
        this.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void clickNextAfterEmail() {
        driver.findElement(nextBtn).click();
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickNextAfterPassword() {
        driver.findElement(passwordNextBtn).click();
    }
}