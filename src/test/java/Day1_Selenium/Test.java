package Day1_Selenium;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		
		WebDriver driver= new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
		
		 WebElement username = driver.findElement(By.id("username"));
		 
		
		 username.sendKeys("student");
		 
		 username.clear();
		 
		
		 username.sendKeys("student");
		 
		 driver.findElement(By.id("password")).sendKeys("Password123");
		 
		 driver.findElement(By.xpath("//button[@id='submit']")).click();
		 
		 WebElement text = driver.findElement(By.xpath("//*[text()='Logged In Successfully']"));
		 
		 String result = text.getText();
		 System.out.println(result);
		 
		 
		 
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
		//driver.quit();

		 
		driver.navigate().to("https://www.w3schools.com/");
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().forward();
		Thread.sleep(2000);
		driver.navigate().refresh();
		 
		 
	}

}
