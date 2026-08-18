9package Handle_different_alert_Iframe;

import java.time.Duration;
import java.util.function.Function;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandleAlertusing_Explicitwait {

	
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		     
		    WebDriverWait MyWait = new WebDriverWait(driver,Duration.ofSeconds(10));  //Explicit wait for Declaration		    
		    
		   Thread.sleep(2000);
		   driver.get("https://demo.automationtesting.in/Alerts.html");
		   driver.manage().window().maximize();
		   

		   Thread.sleep(2000);
		   
		   driver.findElement(By.xpath("//button[@onclick='alertbox()']")).click();   //open alert
		   
		 
		Alert Myalert = MyWait.until(ExpectedConditions.alertIsPresent());
		Thread.sleep(2000);
		System.out.println(Myalert.getText());
		Thread.sleep(2000);
		Myalert.accept();
		
		
		   
		   
		   
		   


	}

}
