import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TakeScreenShot {


	public static void main(String[] args) throws InterruptedException, IOException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		WebElement Fashion = driver.findElement(By.xpath("//span[text()='Fashion']"));
		
		Actions A = new Actions(driver);
		
		A.moveToElement(Fashion).perform();
		
		WebElement EthnicWear = driver.findElement(By.xpath("//a[text()='Women Ethnic']"));
		
		A.moveToElement(EthnicWear).perform();
		
		String parentwindow = driver.getWindowHandle();
		
		WebElement Saree = driver.findElement(By.xpath("//a[text()='Women Sarees']"));
		
		A.click(Saree).perform();
		
		A.click(driver.findElement(By.xpath("//a[text()='ZILVIRA Printed Kanjivaram Jacquard, Art Silk Saree']"))).perform();
		Thread.sleep(10000);
		
		Set<String> AllWindows = driver.getWindowHandles();
		
		for (String X:AllWindows)
		{
			Thread.sleep(3000);
			if(!parentwindow.equals(X))
			{
				driver.switchTo().window(X);
				System.out.println(driver.getTitle());
			}
		}
		
		TakesScreenshot TK = (TakesScreenshot) driver;
		File src = TK.getScreenshotAs(OutputType.FILE);
		File dst = new File("C://Users//varshini.cs//Selenium JRE//ScreenShot/Flipkart.png");
		FileUtils.copyFile(src, dst);
		
		

	}

}
