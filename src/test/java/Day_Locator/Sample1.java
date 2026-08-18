package Day_Locator;

import java.util.LinkedList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By.ByPartialLinkText;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver Driver= new ChromeDriver();
		Driver.get("https://selectorshub.com/xpath-practice-page/");
		 Thread.sleep(2000);
	//	WebElement EnterLastname = Driver.findElement(By.name("email"));  // name locator by.name
		 Thread.sleep(2000);
	//	EnterLastname.sendKeys("hedaoo");
		
	//	 Driver.findElement(By.name("email")).sendKeys("Pawar");  // single
		 
	//	 WebElement searchbox = Driver.findElement(By.id("dt-search-0"));   // id   locator by.name
	//	 boolean status1 = searchbox.isDisplayed();
	//	 System.out.println(status1);
		 
		 
	//	 boolean status = Driver.findElement(By.id("dt-search-0")).isDisplayed(); // single line
	//	 System.out.println(status);
		 
		 
	//     LinkedList & PartialLinkText 
		 
	//	 Driver.findElement(By.linkText("Claim It Here")).click();
	//	 Driver.findElement(By.partialLinkText("Claim")).click();
		
		 // className
	//     List<WebElement> headerLinks = Driver.findElements(By.className("e-n-menu-item"));	 
	//     System.out.println(headerLinks.size());
		 
		 // TagName
		// List<WebElement> Links = Driver.findElements(By.tagName("a"));	 
	   //  System.out.println(Links.size());
	     
	    List<WebElement> images=Driver.findElements(By.tagName("img"));
	 	System.out.println(images.size()); //23
	 	
	 	      //finElement() Vs findElements()
		
	 			//WebElement ele=driver.findElement(By.id("xyz")); //NoSuchElementException
	 			
	 			//List<WebElement> ele=driver.findElements(By.id("xyz")); 
	 			//System.out.println(ele.size());
		 
		 
	     
	     
		 
		 

	}

}
