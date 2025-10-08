import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Sleeper;

public class ActionsClass {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		Thread.sleep(2000);
		
		//DRAG & DROP

		Actions A = new Actions(driver);
		
		WebElement src = driver.findElement(By.xpath(" //a[text()=' BANK ']"));
		WebElement dst = driver.findElement(By.xpath("//ol[@id=\"bank\"]/..//li[@class=\"placeholder\"]"));
		
		A.dragAndDrop(src, dst).perform();
		
		Thread.sleep(2000);
		
		WebElement src1 = driver.findElement(By.xpath(" //a[text()=' 5000']"));
		WebElement dst1 = driver.findElement(By.xpath("//ol[@id=\"amt7\"]/..//li[@class=\"placeholder\"]"));
		
//		A.dragAndDrop(src1, dst1).perform();
		
		//How to perform drag and drop action without using dragAndDrop()?
		
		A.clickAndHold(src1).moveToElement(dst1).release().perform();

		
		
	}

}
