import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeyBoardActionsUsingSendKeys {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		
		
		WebElement x = driver.findElement(By.id("email"));
		x.sendKeys("vengatram");
		WebElement x1 = driver.findElement(By.name("pass"));
		
		//KeyBoard Actions Using Sendkeys
		
		
		x.sendKeys(Keys.CONTROL,"ac");
		x1.sendKeys(Keys.CONTROL,"v");
		Thread.sleep(3000);

		//getCssValue()
		
		WebElement css = driver.findElement(By.xpath("//img[@alt='Facebook']"));
		System.out.println(css.getCssValue("font-size"));
		System.out.println(css.getCssValue("color"));
		System.out.println(css.getCssValue("font-weight"));
		System.out.println(css.getCssValue("font-family"));
		System.out.println(css.getCssValue("background"));
		
		 //To count number of links available in google page
		
		//1. List<WebElement> links = driver.findElements(By.xpath("//a")); OR
		
		//2.
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println(links.size());
		
		// To print all links
		
		for(WebElement lists:links)
		{
			System.out.println(lists.getAttribute("href"));
		}
		
		driver.quit();
		

	}

}
