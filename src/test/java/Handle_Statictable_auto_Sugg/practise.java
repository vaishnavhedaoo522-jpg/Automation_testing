package Handle_Statictable_auto_Sugg;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class practise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.com/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Tv");
		List<WebElement> list = driver.findElements(By.xpath("//div[@id='nav-flyout-searchAjax'] //div[@role='button'] "));
		
		
		System.out.println(list.size());
		
		for(WebElement Listauto : list)
		{
			System.out.println(Listauto.getText());
		}
		
		driver.findElement(By.xpath("(//div[contains(@class,'s-suggestion')])[14]")).click();
		
	}

}
