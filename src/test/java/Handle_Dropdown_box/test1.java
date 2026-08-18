package Handle_Dropdown_box;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class test1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.automationtesting.in/Register.html");
		
		WebElement Skill = driver.findElement(By.id("Skills"));
		
		
		Select Sel= new Select(Skill);
		
		Sel.selectByIndex(10);
		
		Thread.sleep(2000);
		Sel.selectByVisibleText("HTML");
		Thread.sleep(2000);
		Sel.selectByValue("C");
		
		List<WebElement> listofskill = Sel.getOptions();
		System.out.println(listofskill.size());
		
		
		
		for(int i=0;i<listofskill.size();i++)
		{
			System.out.println(listofskill.get(i).getText());
		}
		 List<WebElement> Skill1 = driver.findElements(By.id("Skills"));

		
		
		for(WebElement List:Skill1) 
		{
			List.getText();
		}
		
		
		
	}

}
