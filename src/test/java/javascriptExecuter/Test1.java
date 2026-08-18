package javascriptExecuter;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Test1 {


	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://demo.automationtesting.in/FileUpload.html");
		
		driver.findElement(By.xpath("//input[@id='input-4']")).sendKeys("C:\\Automation\\automationFiles\\Test1.txt");
		
		driver.navigate().to("https://demo.automationtesting.in/Register.html");
		
		WebElement firtname = driver.findElement(By.xpath("//input[@placeholder='First Name']"));
		
		WebElement radio = driver.findElement(By.xpath("//input[@value='Male']"));
		WebElement Checkbox = driver.findElement(By.xpath("//input[@value='Cricket']"));

		
	
	JavascriptExecutor js= (JavascriptExecutor)driver;
	
	
	js.executeScript("arguments[0].setAttribute('value','name')",firtname);
	Thread.sleep(2000);
	js.executeScript("arguments[0].click()",radio);
	Thread.sleep(2000);
	js.executeScript("arguments[0].click()",Checkbox);
	
	js.executeScript("window.scrollTo(0,1000)");
	Thread.sleep(2000);

	js.executeScript("window.scrollTo(1000,0)");
	
	Thread.sleep(2000);

	js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
	Thread.sleep(2000);

	js.executeScript("document.body.style.zoom='30%'");
	
	Thread.sleep(2000);

	js.executeScript("document.body.style.zoom='80%'");  // set zoom level 50%

	

	}
	
}
