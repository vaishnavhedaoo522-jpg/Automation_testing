package Handle_Dropdown_box;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Sample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver= new ChromeDriver();
		
		driver.get("https://practice.expandtesting.com/dropdown");
		
		WebElement dropdown = driver.findElement(By.xpath("//Select[@id='dropdown']"));
		
		Select Sel=new Select(dropdown);
		
		
		List<WebElement> list = Sel.getOptions();
		/*
		for(WebElement droplist:list)
		{
			System.out.println(droplist.getText());
		}
	
	*/
		
		for(int i=0 ;i<=list.size()-1;i++)
		{
			System.out.println(list.get(i).getText());
			if(list.get(i).getText().equals("Option 1"))
			{
				list.get(i).click();
			}
		}
	}

}
