package Handle_Mouse_Actions;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Mouse_Over_Action {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		
		driver.get("https://www.thetesttribe.com/blog/action-class-in-selenium/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	driver.manage().window().maximize();
	
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	WebElement Desktop = driver.findElement(By.xpath("//*[text() ='Events']"));
	Thread.sleep(2000);
	WebElement Mac = driver.findElement(By.xpath("//*[text()='Other Events']"));
		
		Actions act=new Actions(driver);
		
		//Mouse hover
	//	act.moveToElement(Desktop).moveToElement(Mac).click().build().perform();
		act.moveToElement(Desktop).moveToElement(Mac).click().perform();
		
		
	}

}
