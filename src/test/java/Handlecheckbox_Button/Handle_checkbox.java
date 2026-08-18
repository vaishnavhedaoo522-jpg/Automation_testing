package Handlecheckbox_Button;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Handle_checkbox {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver Driver=new ChromeDriver();
		Driver.get("https://testautomationpractice.blogspot.com/");
		
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Driver.manage().window().maximize();
		
		/*// Select checkbox
		Thread.sleep(2000);
		WebElement Checkbox = Driver.findElement(By.id("sunday"));
		boolean result = Checkbox.isSelected();
		System.out.println("check the sunday is selected:"+result);
		Thread.sleep(2000);
		Checkbox.click();
		boolean result1 = Checkbox.isSelected();
		System.out.println("check the sunday is selected:"+result1);
		*/
		//Capturing all the checkboxes
		List<WebElement> Checkboxsize = Driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		System.out.println(Checkboxsize.size());
		
		//Select all the checkboxes
		for(int i=0;i<Checkboxsize.size();i++)
		{
			Checkboxsize.get(i).click();
		}
		
		/*
		for(WebElement chkbox:Checkboxsize)
		{
			chkbox.click();
		}*/
		
		   /*Select last 2 checkboxes
				// total Number of checkboxes-how many checkboxes to be selected= startign index
				//7-3= 4 ( startign index)
				for(int i=4;i<Checkboxsize.size();i++)
				{
					Checkboxsize.get(i).click();
				}*/
				
				/*Select first 2 chekboxes
				
				for(int i=0;i<3;i++)
				{
					Checkboxsize.get(i).click();
				}*/
				
				/*for(int i=0;i<checkboxes.size();i++)
				{
					if(i<2)
					{
					checkboxes.get(i).click();
					}
				}*/
				
				/*//clear/Uncheck checkboxes
				
				//Using normal for loop
				for(int i=0;i<3;i++)
				{
					checkboxes.get(i).click();
				}
				
				Thread.sleep(4000);
				
				/*for(int i=0;i<checkboxes.size();i++)
				{
					if(checkboxes.get(i).isSelected())
					{
					checkboxes.get(i).click();
					}
				}*//*
				
				for(WebElement chkbox:checkboxes)
				{
					if(chkbox.isSelected())
					{
						chkbox.click();
					}
				}
		*/
	}

}
