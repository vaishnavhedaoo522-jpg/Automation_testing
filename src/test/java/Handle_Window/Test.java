package Handle_Window;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();

		driver.get("https://www.redbus.in/hotels");
		
		driver.findElement(By.xpath("(//img)[37]")).click();
		driver.findElement(By.xpath("(//img)[38]")).click();
		driver.findElement(By.xpath("(//img)[39]")).click();
		driver.findElement(By.xpath("(//img)[40]")).click();

		
		Set<String> windowID = driver.getWindowHandles();
		System.out.println(windowID);
		
		List<String> WindowList = new ArrayList(windowID);
		
		
		String ParentID = WindowList.get(0);
		String ChildID1 = WindowList.get(1);
		String ChildID2 = WindowList.get(2);
		String ChildID3 = WindowList.get(3);
		String ChildID4 = WindowList.get(4);
		
		Thread.sleep(2000);
		driver.switchTo().window(ChildID3);
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		Thread.sleep(2000);
		driver.switchTo().window(ChildID4);
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		
		
		
		Thread.sleep(2000);
			driver.switchTo().window(ChildID1);
	       System.out.println(driver.getCurrentUrl());
			System.out.println(driver.getTitle());
			
			Thread.sleep(2000);
		       driver.switchTo().window(ChildID2);
		       System.out.println(driver.getCurrentUrl());
				System.out.println(driver.getTitle());
				
		
			Thread.sleep(2000);
			driver.switchTo().window(ParentID);
	       System.out.println(driver.getCurrentUrl());
			System.out.println(driver.getTitle());

		
	}
	

}
