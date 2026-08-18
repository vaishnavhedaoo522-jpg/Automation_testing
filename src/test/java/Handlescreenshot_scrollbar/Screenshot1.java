package Handlescreenshot_scrollbar;

import java.io.File;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		/*
		//Capture the screenshot of specific section
		
		WebElement featureproduct = driver.findElement(By.xpath("//section[@class='product-grid home-page-product-grid']"));
		  
		File sourfile = featureproduct.getScreenshotAs(OutputType.FILE);
		
		  File destinationfile=new File(System.getProperty("user.dir")+"\\screenshot\\sanpage.png");
		  sourfile.renameTo(destinationfile);
		*/
		  //Capture the screenshot of  webelement
		  WebElement featureproduct = driver.findElement(By.xpath("//img[@title='Show products in category Apparel']"));
		  
			File sourfile = featureproduct.getScreenshotAs(OutputType.FILE);
			
			  File destinationfile=new File(System.getProperty("user.dir")+"\\screenshot\\sanpage1.png");
			  sourfile.renameTo(destinationfile);
		  take
		  
	}
}