package Day_Locator;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isDisplayed {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
WebDriver driver= new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.w3schools.com/jquery/tryit.asp?filename=tryjquery_hide_show");
		
		driver.manage().window().maximize();
		driver.switchTo().frame("iframeResult");
		
	WebElement	text=driver.findElement(By.xpath("//p[text()='If you click on the \"Hide\" button, I will disappear.']"));
		
	driver.findElement(By.id("hide")).click();

		System.out.println(text.isDisplayed());
	}

}
