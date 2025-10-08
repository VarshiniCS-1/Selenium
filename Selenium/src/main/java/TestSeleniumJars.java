import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.decorators.WebDriverDecorator;

public class TestSeleniumJars {

	public static void main(String[] args) throws AWTException, InterruptedException {
		
//		EdgeDriver driver = new EdgeDriver();
//		FirefoxDriver driver = new FirefoxDriver(); 
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.findElement(By.name("q")).sendKeys("Virat Kohli");
		Robot R = new Robot();
		Thread.sleep(2000);
		R.keyPress(KeyEvent.VK_ENTER);
		R.keyRelease(KeyEvent.VK_ENTER);
//		driver.quit();
		
	}
}
