package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseTest {
    public WebDriver driver;  // Shared driver instance
    public WebDriverWait wait;

    // Initialize wait after driver is created
    public void initWait() {
        // Wait with 10 seconds timeout
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

}