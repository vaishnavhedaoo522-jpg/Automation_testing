package Day1_Selenium;

import org.jspecify.annotations.Nullable;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Launch_URL {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
               // TO Cover all the webdriver methods
		
		      WebDriver W = new ChromeDriver();
		      W.get("https://www.makemytrip.com/");
		      W.manage().window().maximize();
		      Thread.sleep(2000);
		      // W.manage().window().minimize();
		      W.navigate().to("https://www.youtube.com/");
		      Thread.sleep(2000);
		      W.navigate().back();
		      Thread.sleep(2000);
		      W.navigate().forward();
		      Thread.sleep(2000);
		      W.navigate().refresh();
		      
		    Thread.sleep(2000);
		    W.quit();
		     // W.close();
		    //   @Nullable
			//String gettitleofpage = W.getTitle();
		       
		    //   System.out.println(gettitleofpage);
		       
		     //  @Nullable
			// String Geturlofpage = W.getCurrentUrl();
		     
		   //    System.out.println(Geturlofpage);
		     
		      
		    
		     //  String source = W.getPageSource();
		     //  System.out.println(source);
		       
		    
		       
		      
		      
		      
		      
		      
		      
		      
		      
	}

}
