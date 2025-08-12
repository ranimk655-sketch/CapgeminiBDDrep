package selectclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Practiceselect {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

	driver.get("https://selenium08.blogspot.com/2019/11/dropdown.html");
		WebElement coun=driver.findElement(By.id("country"));
		Select countrySel=new Select(coun);
		countrySel.selectByValue("IN");
		Thread.sleep(3000);
		
		
}

}