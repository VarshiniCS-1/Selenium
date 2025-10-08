import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class AutoSuggestions {

	public static void main(String[] args) throws InterruptedException {
		

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		//Handling auto-suggestions
		
		driver.findElement(By.name("q")).sendKeys("selenium");
		Thread.sleep(2000);
		
	
		
		 List<WebElement> AllSuggestions = driver.findElements(By.xpath("//span[contains(text(), 'selenium')]"));
		 System.out.println("Counts: " + AllSuggestions.size());
		 
		 for (int i=0; i<AllSuggestions.size(); i++)
		 {
			String text = AllSuggestions.get(i).getText();
			System.out.println(text);
			Thread.sleep(5000);
			
			if(text.equals("selenium jar download"))
			{
				AllSuggestions.get(i).click();
			}
		 }
		 
//		  To click on last suggestion
		 
//		 allSuggestions.get(count - 1).click();
		 
		 for(WebElement Suggestion : AllSuggestions)
		 {
			 if(Suggestion.getText().equalsIgnoreCase("selenium jar download"))
			 {
				 Suggestion.click();
				 break; //break is used to exit the loop once the desired suggestion is found
			 }
		 }

		 
	}

}
