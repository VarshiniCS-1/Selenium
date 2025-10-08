import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class RobotClass1 {

	public static void main(String[] args) throws InterruptedException, AWTException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		Actions a = new Actions(driver);
		WebElement gmail = driver.findElement(By.linkText("Gmail"));
		Thread.sleep(2000);
		//Right click
		a.contextClick(gmail).perform();
		Thread.sleep(2000);
		
		// Using robot class we can open gmail in new tab
		Robot r=new Robot();
		//Come down and Click on Enter
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);


	}

}
