package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.time.Duration;

public class HomePage {
    WebDriver driver;

    // Locators
    By composeBtn = By.xpath("//div[text()='Compose']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        // Correct implicit wait
        this.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public boolean isComposeButtonDisplayed() {
        return driver.findElement(composeBtn).isDisplayed();
    }
}