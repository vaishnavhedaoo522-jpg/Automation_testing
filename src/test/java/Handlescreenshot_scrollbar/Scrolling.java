=1 package Handlescreenshot_scrollbar;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class Scrolling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
         
		// Scroll down
		//js.executeScript("window.scrollBy(0,1000)");
		
		// bottom of page 
	   js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(3000);

		js.executeScript("window.scrollTo(0,300)");
		Thread.sleep(3000);
		
		js.executeScript("window.scrollBy(500,0)");
		
		
	}

}
