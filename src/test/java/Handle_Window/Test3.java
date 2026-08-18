package Handle_Window;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.redbus.in/hotels");
		
		String parentWindow = driver.getWindowHandle();
		
		System.out.println(parentWindow);
		driver.findElement(By.xpath("(//a[@role='link'])[1]")).click();


		Set<String> allWindows = driver.getWindowHandles();

		for(String window : allWindows)
		{
		    if(!window.equals(parentWindow))
		    {
		        driver.switchTo().window(window);

		        System.out.println(driver.getTitle());

		        driver.close();
		    }
		}

		driver.switchTo().window(parentWindow);

	}

}
