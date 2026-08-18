package Handle_Mouse_Actions;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Double_Click_Action {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		 WebDriver driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		
		driver.manage().window().maximize();
		driver.switchTo().frame("iframeResult");
		WebElement box1 = driver.findElement(By.xpath("//input[@id='field1']"));
		WebElement box2 = driver.findElement(By.xpath("//input[@id='field2']"));
		WebElement button = driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		
		Thread.sleep(2000);
		box1.clear();
		box1.sendKeys("Welcome");
		
		//Double action perform on the button
		
		Actions act=new Actions(driver);
		act.doubleClick(button).perform();
		
		//validation : box2 should contains "WELCOME"
		
		 
		String text = box2.getAttribute("value");
		
		System.out.println("captured value :"+text);
		
		if(text.equals("Welcome"))
        {
	  System.out.println("text is copied...");
        }
		else
		{
			System.out.println("text is not copied properly....");
		}
	}

}
