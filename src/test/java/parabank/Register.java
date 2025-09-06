package parabank;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Register {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //1. Open Browser
        driver.get("https://parabank.parasoft.com/parabank/index.htm");


        //2. Klik tombol register
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Register']"))).click();

        //3. Input form
        WebElement firstname =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer.firstName")));
        firstname.sendKeys("Nafa");
        WebElement lastname =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer.lastName")));
        lastname.sendKeys("Urbach");
        WebElement address =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer.address.street")));
        address.sendKeys("Jalan Raya DPR");
        WebElement city =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer.address.city")));
        city.sendKeys("jakarta");
        WebElement state =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer.address.state")));
        state.sendKeys("jakarta barat");
        WebElement zipCode =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer.address.zipCode")));
        zipCode.sendKeys("123456");
        WebElement phoneNumber =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer.phoneNumber")));
        phoneNumber.sendKeys("08129090909090");
        WebElement ssn =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer.ssn")));
        ssn.sendKeys("67864");

        Thread.sleep(5000);

        WebElement username =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer.username")));
        username.sendKeys("Nafa123");
        WebElement password =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer.password")));
        password.sendKeys("NafaAja");
        WebElement repeatpass =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("repeatedPassword")));
        repeatpass.sendKeys("NafaAja");

        WebElement registerbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Register']")));
        registerbtn.click();

    }
}
