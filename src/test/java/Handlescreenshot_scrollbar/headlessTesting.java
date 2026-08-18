 package Handlescreenshot_scrollbar;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
public class headlessTesting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--headless=new"); //setting for headless mode of execution
		
		//if not pass parameter as options then this setting is not applicable for the browser , setting will there
		// if you pass the parameter as options then this setting will be applicable for browser
		// if not mention chromedriver then browser is launch if mention then chromedriver then it will run in the backend
		// headless testing means - Headless Testing means running browser automation without opening the browser UI/window.  The browser works in the background/backend.
        // -Advantages
		//Faster execution
		//Less memory usage
		//Useful in Jenkins / CI-CD
		//Runs in background servers
		// -Disadvantages
		//Cannot see browser actions visually
		//UI issues are harder to debug
		// -Real-Time Usage
        // Used in:
        //Automation testing
		//CI/CD pipelines
		//Regression suites
		//Server execution
		//Simple Definition
        //Headless Testing = Executing test cases without launching the browser UI.
		
		
		 WebDriver driver = new ChromeDriver(options);
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://www.facebook.com/");
		 
		 
		 String act_title = driver.getTitle();
		 System.out.println(act_title);
		 
		 if(act_title.equals("Facebook"))
		 {
			 System.out.println("Test Passed");
		 }
		 else
		 {
			 System.out.println("Test failed");
		 }
		 
		 

	}

}
