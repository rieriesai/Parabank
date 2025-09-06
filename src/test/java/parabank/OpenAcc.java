package parabank;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OpenAcc extends Login{

    public static void main(String[]args) throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        //1. Login
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input [@name='username']")));
        usernameField.sendKeys("Nafa123");
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input [@name='password']")));
        passwordField.sendKeys("NafaAja");

        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input [@value='Log In']")));
        loginBtn.click();

        //2. Open ACcount
        WebElement opnAcc = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@href='openaccount.htm']")));
        opnAcc.click();

        WebElement jnsAcc = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("type")));
        jnsAcc.sendKeys("1");
        Select selectType = new Select(jnsAcc);
        selectType.selectByValue("1");
        WebElement OpenNewAccBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input [@value='Open New Account']")));
        OpenNewAccBtn.click();
    }
}



