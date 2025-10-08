import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClass4 {

	public static void main(String[] args) throws InterruptedException {

//		SELECT:
//			We can perform select by 3 ways
//		    1. SelectByIndex
//			2. SelectByValue
//			3. SelectByVisibletext
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://artoftesting.com/samplesiteforselenium");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		WebElement dd = driver.findElement(By.id("testingDropdown"));
		
		Select s = new Select(dd);
		
//		1. SelectByIndex
		s.selectByIndex(2);
		Thread.sleep(3000);
//		2. SelectByValue
		s.selectByValue("Database");
//		3. SelectByVisibletext
		Thread.sleep(3000);
		s.selectByVisibleText("Automation Testing");
		
		
	}

}
