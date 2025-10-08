import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchingBWTabs {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		Thread.sleep(2000);
		
		driver.switchTo().newWindow(WindowType.TAB);
		Thread.sleep(2000);
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		
		driver.switchTo().newWindow(WindowType.TAB);
		Thread.sleep(2000);
		driver.get("https://www.greenstechnologys.com/");
		
		driver.switchTo().newWindow(WindowType.TAB);
		Thread.sleep(2000);
		driver.get("https://www.geeksforgeeks.org/how-to-select-multiple-options-at-once-in-dropdown-list-in-html5/");
		

		Set<String> allwindows = driver.getWindowHandles();
		
		//For Loop to print all the windows title\
		
		for( String X:allwindows)
		{
			driver.switchTo().window(X);
			System.out.println(driver.getTitle());
			Thread.sleep(2000);

		}
		
		// To switch to window using index
		
		List<String> l=new ArrayList<String>(allwindows);
		//By passing index we can switch the desired window
		driver.switchTo().window(l.get(2));
		System.out.println("You are in: "+driver.getTitle());
	
		
//		for (int i=0; i< l.size(); i++)
//		{
//			driver.switchTo().window(l.get(i));
//			Thread.sleep(2000);
//			String title = driver.getTitle();
//			 System.out.println(title);
//			 Thread.sleep(2000);
//			 if(title.equals("Drag and Drop Action"))
//			 {
//				 driver.switchTo().window(title);
//			 }
//			
//		}
//		
//		driver.quit();
		
	}

}
