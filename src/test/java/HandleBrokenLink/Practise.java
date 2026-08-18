package HandleBrokenLink;

import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.time.Duration;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practise {

	public static void main(String[] args)   {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://www.deadlinkcity.com/");
		
		driver.manage().window().maximize();
		//capture all the links from website
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total number of links :"+links.size());
		int noOfBrokenLinks=0;
		
		for(WebElement linkElement:links)
		{
			
			
			String HrefattValue = linkElement.getAttribute("href");
			
			if(HrefattValue==null || HrefattValue.isEmpty())
			{
				System.out.println("href attribute value is null or empty. So Not possible to check ");
				continue;
			}
			//hit url to the server
			 try
			 {
				 
			
			       URL linkURL = new URL(HrefattValue);  // // converted href value from string to URL format
			       HttpURLConnection conn = (HttpURLConnection) linkURL.openConnection(); // open connection to the server
			       conn.connect(); //connect to server and sent request  the server
			       
			       if(conn.getResponseCode()>=400)
			       {
			    	   System.out.println(HrefattValue+"======> Broken Link");
			    	   noOfBrokenLinks++;
			       }
			       else
			       {
			    	   System.out.println(HrefattValue+"======>  Not a broken link");
			       }
			   
			 }
				catch(Exception e)
				{				
				}
		
            }
		
		System.out.println("Number of broken links:"+noOfBrokenLinks); //42


	}
}
