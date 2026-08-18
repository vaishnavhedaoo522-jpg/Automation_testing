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
import org.openqa.selenium.WebElement;
public class Test12 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		WebDriver driver = new  ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/Frames.html");
		driver.manage().window().maximize();
		
		driver.switchTo().frame("singleframe");
		
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("vaishnav hedaoo");
		
		
		driver.switchTo().defaultContent();

		   driver.findElement(By.linkText("Iframe with in an Iframe")).click();

		
		WebElement frame1 = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
		
		driver.switchTo().frame(frame1);
		
		WebElement text = driver.findElement(By.xpath("//h5[text()='Nested iFrames']"));
		System.out.println(text.getText());  
				
		WebElement frame2 = driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));

		driver.switchTo().frame(frame2);
		
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("vaishnav hedaoo");
		
		
		driver.switchTo().parentFrame();
		System.out.println("new 1"+text.getText());  

		driver.switchTo().defaultContent();
		
driver.findElement(By.linkText("Single Iframe")).click();
		
		
		 

		
		
		
		
	}

}
