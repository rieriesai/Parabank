package parabank;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class Setup {
    protected WebDriver driver;
    protected WebDriverWait wait;

   @BeforeMethod
    void Open() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        System.out.println("Browser is open");
    }
    @AfterMethod
    void tearDown () {
        System.out.println("Browser Closed");
        driver.close();
    }
}

