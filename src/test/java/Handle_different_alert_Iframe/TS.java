package Handle_different_alert_Iframe;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TS {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver= new ChromeDriver();
		
		driver.get("https://www.redbus.in/hotels");
		
	String 	ParentwindoId=driver.getWindowHandle();
		
		System.out.println(ParentwindoId);
		
		driver.findElement(By.xpath("(//*[@class='social___bc160a'])[1]")).click();
		driver.findElement(By.xpath("(//*[@class='social___bc160a'])[2]")).click();
		driver.findElement(By.xpath("(//*[@class='social___bc160a'])[3]")).click();
		driver.findElement(By.xpath("(//*[@class='social___bc160a'])[4]")).click();
		
		Set<String> windowIDS=driver.getWindowHandles();
		
		List<String> WindowList=new ArrayList(windowIDS);
		
		String parentID = WindowList.get(0);
		String ChildID1 = WindowList.get(1);
		String ChildID2 = WindowList.get(2);
		String ChildID3 = WindowList.get(3);
		String ChildID4 = WindowList.get(4);
		
		
		driver.switchTo().window(ChildID4);
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		Thread.sleep(2000);
		driver.switchTo().window(ChildID3);
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		Thread.sleep(2000);
		driver.switchTo().window(ChildID2);
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());

		Thread.sleep(2000);
		driver.switchTo().window(ChildID1);
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		

		Thread.sleep(2000);
		driver.switchTo().window(parentID);
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		
		
	}

}
