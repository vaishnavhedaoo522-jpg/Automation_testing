package Handle_different_alert_Iframe;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Test2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://demo.automationtesting.in/Alerts.html");
		
		driver.findElement(By.linkText("Alert with Textbox")).click();
		
		driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();
		
		WebDriverWait Mywait= new WebDriverWait(driver, Duration.ofSeconds(180));
		
	Alert	Alt=Mywait.until(ExpectedConditions.alertIsPresent());
	
	System.out.println(Alt.getText());
	
	Alt.sendKeys("vaishnav hedaooo");
	
	Alt.accept();
		




		
	}

}
