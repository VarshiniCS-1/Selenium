import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClass2 {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/varshini.cs/OneDrive%20-%20Marlabs%20Inc/Desktop/MultipleDD.html");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
//		DROP DOWN
//		2.MULTIPLE VALUE
//		isMultiple():

		 
		WebElement DDHeader = driver.findElement(By.xpath("(//select[@width=\"300\"])[2]"));
		Select s = new Select(DDHeader);
		System.out.println(s.isMultiple());
		
		//SelectByIndex:
		
		List<WebElement> opt = s.getOptions();
		
		for ( int i=0; i<opt.size(); i++)
		{
			s.selectByIndex(i);
		}
			Thread.sleep(3000);
		

//			
//			Deselect:
//				1. deselect by value
//				2. deselect by index
//				3. deselect by visible text
//				4. deselect all
			
			s.deselectByIndex(0);
			s.deselectByValue("green");
			s.deselectByVisibleText("Yellow");
			
			//OR 
			
			s.deselectAll();
		
	}

}
