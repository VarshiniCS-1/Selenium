import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
//		driver.get("https://artoftesting.com/samplesiteforselenium");
//		driver.manage().window().maximize();
//		
//		//CHECK BOX:	
//		
//		driver.findElement(By.xpath("//input[@class=\"Automation\"]")).click();
//		driver.findElement(By.xpath("//input[@class=\"Performance\"]")).click();
//		
//		driver.quit();
		
		driver.get("https://demoqa.com/checkbox/");
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		Thread.sleep(5000);
//		//CHECK BOX:
		driver.findElement(By.xpath("//button[@title='Expand all']")).click();
		Thread.sleep(2000);
		
//		driver.findElement(By.xpath("//span[text()='Home']")).click();
//		Thread.sleep(2000);
		
		List<WebElement> A = driver.findElements(By.xpath("//span[@class=\"rct-checkbox\"]"));
		System.out.println(A.size());
		
		
		for (int i=0; i < A.size(); i++)
		{
			A.get(i).click();
			Thread.sleep(2000);
		}
//		Thread.sleep(5000);
//		driver.quit();
		
}

}
