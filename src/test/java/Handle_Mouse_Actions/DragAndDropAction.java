package Handle_Mouse_Actions;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class DragAndDropAction {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
        driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
     // Switch to iframe (IMPORTANT STEP)
        driver.switchTo().frame(driver.findElement(
                By.xpath("//div[@rel-title='Photo Manager']//iframe")));

        // Source element (image)
        WebElement source = driver.findElement(By.xpath("//*[@id='gallery']/li[1]"));
        WebElement source1 = driver.findElement(By.xpath("//*[@id='gallery']/li[2]"));
        // Target element (trash box)
        WebElement target = driver.findElement(By.id("trash"));
        WebElement target1 = driver.findElement(By.id("trash"));
        // Perform Drag and Drop
        Actions act = new Actions(driver);
        act.dragAndDrop(source, target).perform();
        Thread.sleep(2000);;
        act.dragAndDrop(source1, target1).perform();		
	}

}
