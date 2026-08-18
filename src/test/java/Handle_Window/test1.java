package Handle_Windo w;

import java.time.Duration;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver Driver = new ChromeDriver();
		 Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	      Driver.get("https://www.redbus.in/");
	      Driver.manage().window().maximize();
  
	      
	      
	      
	      Driver.findElement(By.xpath("//a[@aria-label=\"Bookings\"]")).click();
	    //
	      
	      
	      Driver.findElement(By.xpath("(//a[@class='navOption___a9315a'])[2]")).click();
	      
	      
	    Set<String> windowid = Driver.getWindowHandles();
	    
	    for(String window:windowid)
	    {
	    	
			String windowtiles = Driver.switchTo().window(window).getTitle();
			System.out.println(windowtiles);

			if(windowtiles.equals("Bus Booking Online and Train Tickets at Lowest Price - redBus"))
			{
				Driver.close();
			}
	    }
	}

}
