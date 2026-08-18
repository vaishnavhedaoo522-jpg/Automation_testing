package Handle_Mouse_Actions;

import javax.xml.xpath.XPath;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Testclass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
WebDriver driver = new ChromeDriver();
		
		
		driver.get("https://www.thetesttribe.com/blog/action-class-in-selenium/");
		
		WebElement d1 = driver.findElement(By.xpath("(//a[contains(text(),'Events')])[1]"));
		WebElement d2 = driver.findElement(By.xpath("(//a[contains(text(),'Other Events')])[1]"));

	Actions Act= new Actions(driver);
	
	Act.moveToElement(d1).moveToElement(d2).click().build().perform();
		
		
        

			
		
	}}
		 
		 