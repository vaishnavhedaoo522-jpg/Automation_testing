package Handle_Dropdown_box;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SelectDropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		 ChromeDriver driver = new ChromeDriver();
		 driver.get("https://testautomationpractice.blogspot.com/");
		 
		 Thread.sleep(2000);
		 
		 
		WebElement DropCountryWeb = driver.findElement(By.xpath("//select[@id='country']"));

		 Thread.sleep(2000);
	//	DropCountryWeb.click();
		Select s= new Select(DropCountryWeb);
		 Thread.sleep(4000);
		//s.selectByIndex(3);
		// s.selectByValue("japan");
		// s.selectByVisibleText("India");
		 Thread.sleep(4000);
		 
		 List<WebElement> CountryOptions = s.getOptions();
		 
		System.out.println(CountryOptions.size());
		 
		// printing the country options
		
	/*	for (int i=0 ; i<CountryOptions.size();i++)
		{
			System.out.println(CountryOptions.get(i).getText());
		}
	*/	
		
		//enhance loop
		
		for (WebElement op :CountryOptions)
		{
			System.out.println(op.getText());
		}
		

		

	}

}
