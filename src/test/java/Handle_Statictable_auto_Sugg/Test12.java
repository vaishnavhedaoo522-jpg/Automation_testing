package Handle_Statictable_auto_Sugg;

import java.time.Duration;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Test12 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		
		
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		
		driver.findElement(By.id("APjFqb")).sendKeys("Selenium");
		
		List<WebElement> Serachlist = driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));
		
		for(WebElement W:Serachlist)
		{
			System.out.println(W.getText());
		}
		
		Serachlist.get(6).click();
	/*	
		 WebDriverWait wait1= new WebDriverWait(driver, Duration.ofSeconds(10));
		 List<WebElement> suggestions = wait1.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
			        By.xpath("//ul[@role='listbox']//li//div[@role='option']")));

			suggestions.get(2).click();
*/
	}

}
