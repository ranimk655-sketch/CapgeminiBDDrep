package Webdrivermethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practicegetsize
{
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.instagram.com/");
	Thread.sleep(10000);
	driver.findElement(By.id("compare")).click();
	
	
	String parentId=driver.getWindowHandle();
	Set<String>allWindowIds=driver.getWindowHandles();
	System.out.println(parentId);
	System.out.println(allWindowIds);
	allWindowIds.remove(parentId);
	for(String:winId:allWindowIds)
		driver.switchTo().window(winId);
	Thread.sleep(10000);
	driver.close();
	
	
	//driver.manage().window().fullscreen();
	
	//driver.manage().window().maximize();
	//driver.manage().window().getSize().getWidth();
	
	
	
}
}
