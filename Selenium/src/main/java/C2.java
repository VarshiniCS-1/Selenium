

import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class C2 {

	public static void main(String[] args) throws InterruptedException {
		
		//To open the browser
		ChromeDriver driver = new ChromeDriver();

		// 1. Manage() Methods
		
		//To delete cookies
		driver.manage().deleteAllCookies();
		
		//To set the size of the window
		org.openqa.selenium.Dimension d = new org.openqa.selenium.Dimension(500, 5000);
		driver.manage().window().setSize(d);
		
		//To set the position of the window
		Point p = new Point(250,250);
		driver.manage().window().setPosition(p);
		
		//To maximize the window
		driver.manage().window().maximize();
		
		// 2. navigate() Methods
		
		//To enter the url
		driver.navigate().to("https://www.actitime.com/free-online-trial");
		
		//To navigate to previous page
		driver.navigate().back();
		Thread.sleep(2000);
		
		//To navigate to next page
		driver.navigate().forward();
		Thread.sleep(2000);
		
		//Refresh current web page
		driver.navigate().refresh();
		Thread.sleep(2000);
		
		//Close Browser
		driver.quit();

	}

}
