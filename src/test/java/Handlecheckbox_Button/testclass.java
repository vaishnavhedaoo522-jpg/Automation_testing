package Handlecheckbox_Button;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class testclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.manage().window().maximize();
		
		WebElement Checkbox = driver.findElement(By.xpath("//input[@id='sunday']"));
		Checkbox.click();
		boolean Result = Checkbox.isSelected();
		System.out.println(Result);

		List<WebElement> Checkboxsize = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		System.out.println(Checkboxsize.size());
	/*	
		for(int i=0 ;i<=Checkboxsize.size()-1;i++)
		{
			Checkboxsize.get(i).click();
		}
		*/
		
		
		for(WebElement dp:Checkboxsize)
		{
			dp.click();
		}
		
		
	}

}
