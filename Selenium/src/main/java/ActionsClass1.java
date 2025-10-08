import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClass1 {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		driver.get("https://www.greenstechnologys.com/");
		Thread.sleep(2000);
		
		//MOUSE HOVER ACTION:
//		Handling Drop down menu and Mouse over action:
		
		WebElement dd = driver.findElement(By.xpath("//a[text()='COURSES']"));
				
		Actions A = new Actions(driver);
		A.moveToElement(dd).perform();
		
		WebElement Opt = driver.findElement(By.xpath("//span[text()='UNIX SHELL Scripting Training']"));

		A.click(Opt).perform();
		

	}

}
