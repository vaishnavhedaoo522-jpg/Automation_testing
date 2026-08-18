package Day_Locator;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelected {
	public static void main(String[] args) {
		

	
	WebDriver driver= new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_input_type_checkbox");
	
	driver.manage().window().maximize();
	driver.switchTo().frame("iframeResult");
	
	WebElement checkbox=driver.findElement(By.id("vehicle1"));
	checkbox.click();
	System.out.println(checkbox.isSelected());
	
}
}
