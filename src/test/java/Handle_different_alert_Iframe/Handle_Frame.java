package Handle_different_alert_Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handle_Frame {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		   driver.get("https://demo.automationtesting.in/Frames.html");
		   
		   
		   Thread.sleep(2000);
		   
	 
		  
		   
		   driver.findElement(By.linkText("Iframe with in an Iframe")).click();
		   Thread.sleep(2000);

		   // Switch to Parent Frame
		   WebElement frame1 = driver.findElement(
		           By.xpath("//div[@id='Multiple']//iframe")
		   );
		   driver.switchTo().frame(frame1);

		   // Verify Text
		   String text = driver.findElement(
		           By.xpath("//h5[text()='Nested iFrames']")
		   ).getText();

		   System.out.println(text);

		   // Switch to Child Frame
		   WebElement frame2 = driver.findElement(
		           By.xpath("//iframe[@src='SingleFrame.html']")
		   );
		   driver.switchTo().frame(frame2);

		   // Enter Text
		   WebElement textbox = driver.findElement(
		           By.xpath("//input[@type='text']")
		   );
		   textbox.sendKeys("Vaishnav Hedaoo");
		   
		driver.switchTo().parentFrame();
		  boolean text1 = driver.findElement(
		           By.xpath("//h5[text()='Nested iFrames']")
		   ).isDisplayed();
    System.out.println(text1);
    
    driver.switchTo().defaultContent();
    
    driver.findElement(By.linkText("Single Iframe")).click();
    
    driver.switchTo().frame("singleframe");
	   Thread.sleep(2000);
	   WebElement textbox3 = driver.findElement(By.xpath("//input[@type='text']"));
	   textbox3.sendKeys("Vaishnav hedaoo");
    
	}

}
