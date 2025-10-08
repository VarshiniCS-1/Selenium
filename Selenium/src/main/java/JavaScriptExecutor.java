import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;

public class JavaScriptExecutor {

	public static void main(String[] args) throws InterruptedException {


		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		driver.get("https://demoqa.com/text-box");
		
		//Write a Script to scroll web page upto specified element
		
		JavascriptExecutor Script = (JavascriptExecutor) driver ;
		
		// assign up to which path we want to down

		WebElement element = driver.findElement(By.xpath("//h1[text()='Text Box']"));
		
		//scroll down up to particular path

		Script.executeScript("arguments[0].scrollIntoView(true)", element);
		Thread.sleep(2000);
//		element.click();
		
		WebElement FullName = driver.findElement(By.id("userName"));
		
		Script.executeScript("arguments[0[.setAttribute('style','background: yellow;border: solid 2px green')", FullName);
		FullName.sendKeys("Varshini CS");

	}

}
