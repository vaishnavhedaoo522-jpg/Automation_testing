package Handle_different_alert_Iframe;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();
		   driver.get("https://demo.automationtesting.in/Alerts.html");
		   
		   driver.findElement(By.cssSelector("button[class='btn btn-danger']")).click();
		   
		   Alert alert1 = driver.switchTo().alert();
		   
		   alert1.accept();
		      
		 
		   driver.findElement(By.linkText("Alert with OK & Cancel")).click();
		
		   Thread.sleep(2000);
		   driver.findElement(By.xpath("//button[text()='click the button to display a confirm box ']")).click();
		   
		   Alert alert2 = driver.switchTo().alert();
		   
		   alert2.dismiss();
		   
		   driver.findElement(By.linkText("Alert with Textbox")).click();
		   
		   driver.findElement(By.xpath("//button[@onclick=\"promptbox()\"]")).click();
		   
		   Alert alert3 = driver.switchTo().alert();
		   
		  String text = alert3.getText();
		  
		  System.out.println(text);
		  alert3.sendKeys("vaishnavhedaoo");
		  
		  alert3.accept();
		  		   

		  
		  
		  
	}

}
