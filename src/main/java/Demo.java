import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Demo {

    public static void main(String[] args) {

        String fruitName = "Apple";

        ChromeOptions options1 = new ChromeOptions();
        //Opening Chrome in Private Window
        // options1.addArguments("--incognito");

        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));

        driver.get("https://rahulshettyacademy.com/upload-download-test/index.html");

        driver.findElement(By.cssSelector("#downloadButton")).click();

        // C:\Users\hp\Downloads

        WebElement upload = driver.findElement(By.cssSelector("input[type='file']"));

        upload.sendKeys("C:\\Users\\hp\\Downloads\\download.xlsx");


        //Wait for success messge to show up and wait for disappear
        By toastLocator = By.cssSelector(".Toastify__toast-body div:nth-child(2)");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".Toastify__toast-body div:nth-child(2)")));

        String toastText = driver.findElement(By.cssSelector(".Toastify__toast-body div:nth-child(2)")).getText();

        System.out.println(toastText);

        Assert.assertTrue(toastText.equalsIgnoreCase("Updated Excel Data Successfully."));

        wait.until(ExpectedConditions.invisibilityOfElementLocated(toastLocator));

        String priceColumn = driver.findElement(By.xpath("//div[text()='Price']")).getAttribute("data-column-id");

        String actualPrice = driver.findElement(By.xpath("//div[text()='"+fruitName+"']/parent::div/parent::div/div[@id='cell-"+priceColumn+"-undefined']")).getText();

        System.out.println(actualPrice);

        Assert.assertEquals("345",actualPrice); // Assuming the price of Apple is 120

        driver.quit();
    }
}















