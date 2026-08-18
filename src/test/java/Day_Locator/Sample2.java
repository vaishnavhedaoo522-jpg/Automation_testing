package Day_Locator;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Sample2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		 WebDriver Driver = new ChromeDriver();
		 Driver.get("https://selectorshub.com/xpath-practice-page/");
		 Thread.sleep(1000);
		 
		 //Xpath with single attribute
		 
		 WebElement email = Driver.findElement(By.xpath("//input[@title='Email']"));
		 email.sendKeys("vaishnvhedaoo29@gmail.com");
		 Thread.sleep(2000);
		 email.clear();
		 
		//Xpath with single attribute
		 
		/* WebElement pass = Driver.findElement(By.xpath("//input[@title='Password'][@id='pass']"));
		  pass.sendKeys("vaishnvhedaoo29");
		  
		  Thread.sleep(1000);
		  pass.clear();
		*/  

		 

			//xpath with text() - inner text
	/*	 WebElement link = Driver.findElement(By.xpath("//*[text() ='Get Free Access of Advanced XPath and CSS Selector Paid Course.']"));
		boolean result = link.isDisplayed();
		 System.out.println(result);
		 link.click();
		   
		  String NameLink = link.getText();
		     System.out.println(NameLink);
		*/  		     		     
			//https://demo.opencart.com/
			/*boolean displaystatus=driver.findElement(By.xpath("//h3[text()='Featured']")).isDisplayed();
			System.out.println(displaystatus);
			
			String value=driver.findElement(By.xpath("//h3[text()='Featured']")).getText();
			System.out.println(value);
			
			
		//xpath with contains()
		//Search
		//driver.findElement(By.xpath("//input[contains(@placeholder,'Sea')]")).sendKeys("Tshirts");
		//xpath with start-with()
		//driver.findElement(By.xpath("//input[starts-with(@placeholder,'Sea')]")).sendKeys("Tshirts");
		
		
		
			//chianed xpath
		 boolean status=driver.findElement(By.xpath("//div[@id='logo']/a/img")).isDisplayed();
		System.out.println(status);
		
					
			*/
		 
		/* WebElement select = Driver.findElement(By.xpath("//input [@value='25']"));    //isSelected 
		    boolean result1 = select.isSelected();
		    System.out.println(result1);
		    Thread.sleep(1000);
		    select.click();
		    boolean result2 = select.isSelected();
		    System.out.println(result2);
		    
		    */
		//xpath with contains()
		WebElement enabled = Driver.findElement(By.xpath("//button[contains(@value ,'Submit')]"));
		boolean result3 = enabled.isEnabled();
		System.out.println(result3);
		

		
		 
		 
		    
		    
		    
	}

}
