
package Handle_Window;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class testclass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.redbus.in/hotels");

		String parentWindow = driver.getWindowHandle();

		// Click social media icons
		driver.findElement(By.xpath("(//img[@class='social___bc160a'])[1]")).click();
		driver.findElement(By.xpath("(//img[@class='social___bc160a'])[2]")).click();
		driver.findElement(By.xpath("(//img[@class='social___bc160a'])[3]")).click();
		driver.findElement(By.xpath("(//img[@class='social___bc160a'])[4]")).click();

		// Get all windows
	 Set<String> windowIDs = driver.getWindowHandles();
	  List<String> windowList = new ArrayList(windowIDs);
	       
	       String parentID=windowList.get(0);
			String childID1=windowList.get(1);
			 String childID2=windowList.get(2);
				String childID3=windowList.get(3);				 
				String childID4=windowList.get(4);
					
			//switch to child window
					Thread.sleep(2000);
			driver.switchTo().window(childID1);
			System.out.println(driver.getTitle());
			System.out.println(driver.getCurrentUrl());
			Thread.sleep(2000);
			driver.switchTo().window(childID2);
			System.out.println(driver.getTitle());
			System.out.println(driver.getCurrentUrl());
			Thread.sleep(2000);
			driver.switchTo().window(childID3);
			System.out.println(driver.getTitle());
			System.out.println(driver.getCurrentUrl());
			Thread.sleep(2000);
			driver.switchTo().window(childID4);
			System.out.println(driver.getTitle());
			System.out.println(driver.getCurrentUrl());
			/*
			//switch to parent window
			Thread.sleep(2000);
			driver.switchTo().window(parentID);
			System.out.println(driver.getTitle());
			System.out.println(driver.getCurrentUrl());
			
			*/
	

		// Switch back to RedBus
		driver.switchTo().window(parentWindow);
		System.out.println("Back to RedBus");
      
	

	}
		
		
		
		
	}

