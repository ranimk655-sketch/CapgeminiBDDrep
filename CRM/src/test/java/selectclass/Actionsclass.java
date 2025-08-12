package selectclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actionsclass {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToMultiple?sublist=3");

Actions act = new Actions(driver);

WebElement src=driver.findElement(By.id("dragElement4"));
src.click();
WebElement Dst=driver.findElement(By.id("dropzone1"));
Dst.click();
act.dragAndDrop(src,Dst).build().perform();

Thread.sleep(2000);
}
}