 package Handle_Mouse_Actions;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Right_Click_Action {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		
		driver.manage().window().maximize();
		
		WebElement RightClickAction = driver.findElement(By.xpath("(//*[text()='right click me'])[1]"));
		
		 Actions act = new Actions(driver);
		 Thread.sleep(2000);
		 //Right Click action
		 act.contextClick(RightClickAction).perform();
		 Thread.sleep(2000);
		 // Click on copy
		 driver.findElement(By.xpath("//*[text()='Copy']")).click();
		 
		 //Close Alert box
		 Thread.sleep(2000);
		 driver.switchTo().alert().accept();
		 
		

	}

}
