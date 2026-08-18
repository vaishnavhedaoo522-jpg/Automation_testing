package Handle_different_alert_Iframe;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandAlerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		   WebDriver driver = new ChromeDriver();
		   driver.get("https://demo.automationtesting.in/Alerts.html");
		   
		   Thread.sleep(2000);
		   
		   driver.findElement(By.xpath("//button[@onclick='alertbox()']")).click();
		   
		   Thread.sleep(2000);
           Alert alert = driver.switchTo().alert();
           alert.accept();
           
           Thread.sleep(5000);
           
           driver.findElement(By.linkText("Alert with OK & Cancel")).click();
           Thread.sleep(2000);
           driver.findElement(By.xpath("//button[@onclick='confirmbox()']")).click();
           Alert alert1 = driver.switchTo().alert();
           Thread.sleep(2000);
           alert1.dismiss();
           Thread.sleep(2000);
           driver.findElement(By.linkText("Alert with Textbox")).click();
           driver.findElement(By.xpath("//button[@onclick=\"promptbox()\"]")).click();
           Alert alert2 = driver.switchTo().alert();
           String alerttext = alert2.getText();
           System.out.println(alerttext);
           Thread.sleep(5000);
         
           alert2.sendKeys("vaisnav vhedaoo");
           Thread.sleep(5000);
           alert2.accept();
           alert2.d
           
	}

}
