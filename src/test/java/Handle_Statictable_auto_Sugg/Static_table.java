package Handle_Statictable_auto_Sugg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Static_table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get("https://www.w3schools.com/html/html_tables.asp");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().window().maximize();
		//1.locate all Row
		List<WebElement> table = driver.findElements(By.xpath("//table[@id='customers']/tbody/tr"));
		
		//total Row
		
		int Totalrow = table.size();
		
		for(int i=2; i<=Totalrow ;i++)
		{
			 List<WebElement> column = driver.findElements(By.xpath("//table[@id='customers']/tbody/tr [" + i + "]/td"));
			
			 for(int j=1 ;j<=column.size(); j++)
			 {
				   String data = driver.findElement(By.xpath("//table[@id='customers']/tbody/tr [" + i + "]/td["+ j +"]")).getText();
			System.out.print(data +" ");
			 }
			 
			 System.out.println();
		}
		
	}

}
