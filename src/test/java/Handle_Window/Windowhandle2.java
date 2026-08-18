package Handle_Window;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windowhandle2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver Driver = new ChromeDriver();
		 Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	      Driver.get("https://www.redbus.in/");
	      Driver.manage().window().maximize();
   
	      
	      
	      
	      Driver.findElement(By.xpath("//a[@aria-label=\"Bookings\"]")).click();
	    //
	      
	      
	      Driver.findElement(By.xpath("(//a[@class='navOption___a9315a'])[2]")).click();
	      
	       Set<String> windowIDs = Driver.getWindowHandles();
	       

			for(String winid:windowIDs)
			{
				String title=Driver.switchTo().window(winid).getTitle();
			//	String url=Driver.switchTo().window(winid).getCurrentUrl();
				
				
				System.out.println(title);  //Online Bus tickets Booking, AC Volvo Booking, 250 INR CB On Bus Reservation
          //                                             |
			//	      
                               
				if(title.equals("Bus Booking Online and Train Tickets at Lowest Price - redBus")|| title.equals("some other title") )
				{
					Driver.close();
				
				}
				
			}

	}

}
