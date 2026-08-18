package Handle_Statictable_auto_Sugg;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Test2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		List<WebElement> tablerow = driver.findElements(By.xpath("//table [@name='BookTable']//tr"));
		
		List<WebElement> column = driver.findElements(By.xpath("//table [@name='BookTable']//th"));
		
	String row = driver.findElement(By.xpath("(//table [@name='BookTable']//tr)[2]")).getText();
		
System.out.println(row);
		
	
	
		System.out.println(tablerow.size());
		
		for(int i=0 ; i<tablerow.size();i++)
		{
			System.out.println(tablerow.get(i).getText());
		}
	
		
		String text = driver.findElement(By.xpath("//table [@name='BookTable']//tr[2]//td[2]")).getText();
		
		System.out.println(text);
		
		
	
	}

}
