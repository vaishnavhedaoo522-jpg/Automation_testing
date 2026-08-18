package Handle_Statictable_auto_Sugg;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Google_Search_auto_Suggestion_Dropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("q")).sendKeys("Selenium");
		Thread.sleep(2000);
		 List<WebElement> Serachlist = driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));
		System.out.println(Serachlist.size());  // //div[contains(@class ,'lnnVSe')]
		
		for(WebElement s : Serachlist)
		{
		    System.out.println(s.getText());
		}
		for(int i=0;i<=Serachlist.size();i++)
		{
			System.out.println(Serachlist.get(i).getText());
			if(Serachlist.get(i).getText().equals("selenium rich foods"));
			{
				Serachlist.get(i).click();
				break;
			}
		}
	}

}
