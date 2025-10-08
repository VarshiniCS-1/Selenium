import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClass5 {
	
	private static final Object[] A = null;

	public static void main(String[] args) throws InterruptedException {
		
//		DROP DOWN
//		1.SINGLE VALUE
//		To print all the options:
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://artoftesting.com/samplesiteforselenium");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		WebElement dd = driver.findElement(By.id("testingDropdown"));
		
		Select s = new Select(dd);
		List<WebElement> dropdown = s.getOptions();
		
		// To get all values using for loop method 1
		for ( WebElement A:dropdown)
		{
			// To print ALL texts
			System.out.println(A.getText());
			
			//To print all values
			
//			System.out.println(A.getAttribute("value"));
		}	
		
		System.out.println("FOR LOOP METHOS 1 is COMPLETE HERE");
		
		// To get all values using for loop method 1
		
		for (int i=0; i< dropdown.size(); i++)
		{
			System.out.println(dropdown.get(i).getAttribute("value"));
		}
		
	}

}
