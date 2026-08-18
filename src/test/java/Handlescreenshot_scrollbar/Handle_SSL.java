package Handlescreenshot_scrollbar;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.WebDriver;
public class Handle_SSL {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions options=new ChromeOptions();
		options.setAcceptInsecureCerts(true);   //BY Default is false --- accept SSL Certification. FROM THE WEBPAGE
		
		//SSL is a security protocol used to encrypt data between browser and server for safe communication.
		//
		
		// if mention object of chromeOptions setting in the chromedriver clon then above setting will apply otherwise not apply
		
		 WebDriver driver = new ChromeDriver(options);
		 driver.get("https://expired.badssl.com/");
		 
		 System.out.println("Title of the page :"+driver.getTitle()); //Privacy error
                                                                      // expired.badssl.com
	}

}
