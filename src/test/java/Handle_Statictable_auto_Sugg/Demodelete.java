package Handle_Statictable_auto_Sugg;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Demodelete {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("TV");
		
		 List<WebElement> list = driver.findElements(By.xpath("//div[@class='left-pane-results-container']//div[@role='button']"));
		
		 list.get(5).click();
		
		/*
		for(WebElement li:list)
		{
			System.out.println(li.getText());
		}
		
	
		 
		 for(int i=0 ;i<=list.size()-1;i++)
		 {
			 System.out.println(list.get(i).getText());
			 if(list.get(i).getText().equals("tv 65 inch"));
			 {
				 list.get(i).click();
				 break;
			 }
		 }
		
			*/
		
	}

}
