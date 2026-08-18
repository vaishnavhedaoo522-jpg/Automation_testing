package Handle_Statictable_auto_Sugg;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Staticpractise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.w3schools.com/html/html_tables.asp");
		
		driver.manage().window().maximize();
		
		List<WebElement> Staticrow = driver.findElements(By.xpath("//div[@class='w3-white w3-padding notranslate w3-padding-16']//tr"));
		List<WebElement> Staticcolumn = driver.findElements(By.xpath("//div[@class='w3-white w3-padding notranslate w3-padding-16']//th"));
System.out.println(Staticrow.size());

System.out.println(Staticcolumn.size());
	
		System.out.println("Company"+"\t"+"Contact"+"\t"+"Country");

	/*	
		for(int i=2;i<=Staticrow.size();i++)
		{
			for(int c=1; c<=Staticcolumn.size();c++)
			{
				String value=driver.findElement(By.xpath("//div[@class='w3-white w3-padding notranslate w3-padding-16']//tr["+i+"]//td["+c+"]")).getText();
				
				System.out.print(value+"\t");
			}
			System.out.println();
		}
		
		
		for(WebElement w:Staticcolumn)
		{
			System.out.println(w.getText());
		}
		*/
		
	for(int c=2; c<=2;c++)
	{
		for(int i=2;i<=Staticrow.size();i++)
		{
			String value=driver.findElement(By.xpath("//div[@class='w3-white w3-padding notranslate w3-padding-16']//tr["+i+"]//td["+c+"]")).getText();
System.out.println(value+"\t");
		}
		
		
		//3) Read data from specific row and column (ex: 5th row and 1st colum)

		String value3=driver.findElement(By.xpath("//div[@class='w3-white w3-padding notranslate w3-padding-16']//tr[5]//td[2]")).getText();
System.out.println(value3);
	}
	}
	
	//5) Print book names whose author is Mukesh


}
