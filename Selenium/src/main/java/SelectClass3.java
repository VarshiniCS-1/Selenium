import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClass3 {

	public static void main(String[] args) {

		ChromeDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/varshini.cs/OneDrive%20-%20Marlabs%20Inc/Desktop/MultipleDD.html");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		 
		WebElement DDHeader = driver.findElement(By.xpath("(//select[@width=\"300\"])[2]"));
		Select s = new Select(DDHeader);
		s.selectByIndex(0);
		s.selectByIndex(1);
		s.selectByIndex(2);	
		s.selectByValue("orange");
		
		//getAllSelectedOptions()
		
				List<WebElement> selected = s.getAllSelectedOptions();
				
				for (WebElement A : selected)
				{
					System.out.println(A.getText());
					
				}

	}

}
