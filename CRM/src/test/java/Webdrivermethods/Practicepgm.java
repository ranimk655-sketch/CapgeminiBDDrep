
package Webdrivermethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practicepgm {
public static void main(String[] args) 
{
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://shoppersstack.com/");
	WebElement pincodeInput = driver.findElement(By.id("pincodeInput")); // Replace with correct locator if needed
    pincodeInput.sendKeys("560001");
    WebElement checkButton = driver.findElement(By.xpath("//button[text()='Check']")); // Adjust locator as needed
    checkButton.click();
    try {
        Thread.sleep(3000); // Just to observe result (not recommended for real tests)
    } catch (InterruptedException e) {
        e.printStackTrace();
    }

    driver.quit();
    
    
}
}
