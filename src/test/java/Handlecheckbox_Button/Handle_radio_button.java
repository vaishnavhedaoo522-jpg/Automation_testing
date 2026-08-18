package Handlecheckbox_Button;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handle_radio_button {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver Driver=new ChromeDriver();
		Driver.get("https://testautomationpractice.blogspot.com/");
		
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Driver.manage().window().maximize();
		
		// Select checkbox
		Thread.sleep(2000);
		
		WebElement radio = Driver.findElement(By.xpath("//input[@type='radio']"));
		boolean Result = radio.isSelected();
		System.out.println("check the radio button is selected :"+Result);
		radio.click();
		System.out.println("after radio button click check is it selected :"+radio.isSelected());
		
		//Capturing all the checkboxes
		   List<WebElement> radiosize = Driver.findElements(By.xpath("//input[@type='radio' and @class='form-check-input'] "));
		   System.out.println("size radio button : "+radiosize.size());
		   
		   // select all radio button
		   for (int i=0;i<=radiosize.size();i++)
		   {
			   radiosize.get(i).click();
		   }
		   
		     
		


	}

}
