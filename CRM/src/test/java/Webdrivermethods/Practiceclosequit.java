package Webdrivermethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practiceclosequit {
	
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://shoppersstack.com/products_page/46");
      Thread.sleep(7000);
      //will clic
   driver.findElement(By.id("compare")).click();
   driver.quit();
//		System.out.println(driver.getPageSource());
//		driver.findElement(By.linkText("youtube")).click();
	}

}

