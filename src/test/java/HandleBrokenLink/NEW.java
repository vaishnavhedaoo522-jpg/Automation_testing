package HandleBrokenLink;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NEW {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		System.out.println(links.size());
		
		int NoOfBrokenLinks=0;
		
		for(WebElement linkElement :links )
		{
			@Nullable
			String hrefAttvalue = linkElement.getAttribute("href");
			
			if(hrefAttvalue==null ||hrefAttvalue.isEmpty())
			{
				System.out.println("href attribute value is null or empty , it is not possible to check");
				continue;
			}
			
			try
			{
				URL LinkUrl= new URL(hrefAttvalue);
				HttpURLConnection conn=(HttpURLConnection) LinkUrl.openConnection();
				conn.connect();
				if(conn.getResponseCode()>=400)
				{
					System.out.println(hrefAttvalue+">======== Broken link");
					NoOfBrokenLinks++;
					
				}
				else
				{
					System.out.println(hrefAttvalue+">========= is not a Broken link");
				}
				
			}
			
			catch (Exception e) {
				// TODO: handle exception
			}
			
		}
		System.out.println("no of broken links"+NoOfBrokenLinks);
		
	}

}
