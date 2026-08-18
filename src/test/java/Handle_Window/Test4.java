package Handle_Window;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Test4 {

	
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.redbus.in/hotels");
		
		String parentwindowid = driver.getWindowHandle();
		driver.findElement(By.xpath("(//a[@role='link'])[1]")).click();
		
		Set<String> allwindowid = driver.getWindowHandles();
		
		for(String window:allwindowid)
		{
			if(!window.equals(parentwindowid))
			{
				driver.switchTo().window(window);
				System.out.println(driver.getTitle());
				driver.close();
			}
		}
		
		driver.switchTo().window(parentwindowid);
		
		
		
	}
}
