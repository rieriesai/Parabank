package parabank;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class CaseOrder extends Setup {
    @Test
    void Login() throws InterruptedException {
    WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input [@name='username']")));
    usernameField.sendKeys("Nafa123");
    WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input [@name='password']")));
    passwordField.sendKeys("NafaAja");

    WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input [@value='Log In']")));
    loginBtn.click();

}

}
