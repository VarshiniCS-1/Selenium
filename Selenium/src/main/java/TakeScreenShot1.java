import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakeScreenShot1 {

	public static void main(String[] args) throws IOException, InterruptedException {


		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		driver.get("https://demoqa.com/text-box");
		
		Thread.sleep(2000);
		
		// Take Screenshot
		
		TakesScreenshot TK = (TakesScreenshot)driver;
		
		File src = TK.getScreenshotAs(OutputType.FILE);
		File dst = new File("C://Users//varshini.cs//Selenium JRE//ScreenShot/Test.png");
		FileUtils.copyFile(src, dst);
		
		driver.quit();
			

	}

}
