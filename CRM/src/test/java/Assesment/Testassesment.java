package Assesment;


import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Testassesment 
{


public static void main(String[] args) throws IOException, InterruptedException {
	WebDriver driver=new ChromeDriver();
	
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    
    driver.get("https://www.ebay.com/");
    
 
    driver.findElement(By.id("gh-ac")).sendKeys("mobile");
    
    
    WebElement categoryDropdown = driver.findElement(By.id("gh-cat"));
    
  
    Select select = new Select(categoryDropdown);
    select.selectByVisibleText("Cell Phones & Accessories"); 
    
   
    driver.findElement(By.id("gh-search-btn")).click();
    
    driver.findElement(By.className("s-card__image")).click();
    
    driver.findElement(By.id("atcBtn_btn_1")).click();
    
   

    WebElement goToCartBtn = new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.elementToBeClickable(By.className("ux-call-to-action fake-btn fake-btn--fluid fake-btn--large fake-btn--primary")));
    
    File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
    File dest = new File("cart_screenshot.png");
    FileHandler.copy(src, dest);
    System.out.println("Screenshot captured: cart_screenshot.png");
    
}

}

  

