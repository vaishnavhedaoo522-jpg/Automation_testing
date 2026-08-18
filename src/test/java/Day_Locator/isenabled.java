package Day_Locator;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isenabled {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver= new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_pushbutton_disabled2");
		
		driver.manage().window().maximize();
		driver.switchTo().frame("iframeResult");
		WebElement button = driver.findElement(By.id("myBtn"));
		
		driver.findElement(By.xpath("//*[@onclick='myFunction()']")).click();
		
		boolean Result = button.isEnabled();
		System.out.println(Result);
		 
		
		

	}

}
