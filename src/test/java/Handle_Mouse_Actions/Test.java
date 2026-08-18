package Handle_Mouse_Actions;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
		
		WebElement RightClick = driver.findElement(By.xpath("//span[contains(text() ,'right click me')]"));
		
		
		Actions Act= new Actions(driver);
		Act.contextClick(RightClick).build().perform();
		
	   //    driver.findElement(By.xpath("(//ul[@class='context-menu-list context-menu-root']//li)[2]")).click();
		
		List<WebElement> list = driver.findElements(By.xpath("//ul[@class='context-menu-list context-menu-root']//li"));
		
		System.out.println(list.size());
		
		for(int i=0 ;i<list.size();i++)
		{
			System.out.println(list.get(i).getText());
		}
	}

	}


