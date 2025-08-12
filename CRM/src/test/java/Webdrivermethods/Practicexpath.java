package Webdrivermethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class Practicexpath
{
public static void main(String[] args) throws InterruptedException {
	WebDriver driver= new ChromeDriver ();
	
	

			driver.manage().window().maximize();
			driver.get("https://demowebshop.tricentis.com/");
			Thread.sleep(1000);
			driver.findElement(By.linkText("Log in")).click();
			Thread.sleep(2000);
			driver.findElement(By.cssSelector("input[value='Log in']")).click();
			Thread.sleep(2000);
			WebElement print = driver.findElement(By.xpath("//span[contains(text(),'Login')]"));
			System.out.println(print.getText());
	}

	
	
}

