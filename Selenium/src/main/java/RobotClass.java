import java.awt.AWTException;
import java.awt.Robot;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RobotClass {

	public static void main(String[] args) throws InterruptedException, AWTException {


		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/upload/");
		Thread.sleep(2000);
//		WebElement demotitle = 
		driver.findElement(By.xpath("//a[text()='Demo Site']"));
		
//		WebDriverWait wait = new WebDriverWait(driver, null);
//		wait.until(ExpectedConditions.visibilityOf(demotitle));
		
//		Wait wait = new FluentWait(driver).withTimeout(Duration.ofSeconds(200)).pollingEvery(Duration.ofSeconds(200)).ignoring(Exception.class);
//		wait.until(ExpectedConditions.visibilityOf(demotitle));
		
//		driver.manage().timeouts().implicitlyWait(500,TimeUnit.SECONDS);
		
//		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//input[@class=\"upload_txt\"]")).click();
		String path = "C:\\Users\\varshini.cs\\Selenium JRE\\ScreenShot\\Test.png";
		StringSelection selection = new StringSelection(path);
		
		Robot R = new Robot();
		R.keyPress(KeyEvent.VK_CONTROL);
		R.keyPress(KeyEvent.VK_V);
		
		Thread.sleep(2000);
		R.keyRelease(KeyEvent.VK_CONTROL);
		R.keyRelease(KeyEvent.VK_V);
		
		Thread.sleep(2000);
		R.keyPress(KeyEvent.VK_ENTER);
		R.keyPress(KeyEvent.VK_ENTER);
	

	}

}
