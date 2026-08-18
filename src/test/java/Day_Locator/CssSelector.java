package Day_Locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		/*CSS Selector
          --
          CSS - Cascading Style Sheets
          tag id			tag#id
          tag class		tag.classname
          tag attribute   	tag[attribute="value"]
          tag class attribute 	tag.classname[attribute="value"]	 
		 */
		
		
		WebDriver Driver= new ChromeDriver();
		Driver.get("https://selectorshub.com/xpath-practice-page/");
		 Thread.sleep(2000);

		 // tag id         tag#id 
		// Driver.findElement(By.cssSelector("input#inp_val")).sendKeys("vaishnavhedaoo29@gmail.com");  //tag#id
		// Driver.findElement(By.cssSelector("#inp_val")).sendKeys("vaishnavhedaoo29@gmail.com");        // #id
		 
		 
		 //tag class		tag.classname
		//Driver.findElement(By.cssSelector("input.form-control")).sendKeys("9096691378"); //tag.classname
		 //  Driver.findElement(By.cssSelector(".form-control")).sendKeys("9096691378");    //.classname
		 
		 //tag attribute   	tag[attribute='value']
		// Driver.findElement(By.cssSelector("input[name='Password']")).sendKeys("Rahul@123"); //tag[attribute='value']
		// Driver.findElement(By.cssSelector("[name='Password']")).sendKeys("vasihnav@123");   //[attribute='value']
		 
		//tag class attribute 	tag.classname[attribute="value"] 
	    //Driver.findElement(By.cssSelector("input.form-control[name='mobile number']")).sendKeys("9970963258"); //tag.classname[attribute="value"]
		//Driver.findElement(By.cssSelector(".form-control[name='mobile number']")).sendKeys("9970963258");      //.classname[attribute="value"]
		//  Driver.findElement(By.cssSelector("[name='mobile number']")).sendKeys("9970963258");                   // [attribute='value']
	} 

}
