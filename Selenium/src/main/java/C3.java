import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class C3 {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://adactin.com/HotelApp/index.php");
		driver.manage().window().maximize();
		
		//LOCATORS:
		
		//1.Adactin hotel login using id/name:
		
		WebElement x = driver.findElement(By.id("username"));
		x.sendKeys("vengatram");
		WebElement x1 = driver.findElement(By.name("password"));
		x1.sendKeys("vengat@123445");
		WebElement x2 = driver.findElement(By.id("login"));
		x2.click();
		
		
		//2.Adactin hotel login using LinkText:
		
//		WebElement x3 = driver.findElement(By.linkText("Forgot Password?"));
//		x3.click();
	
		//3.Adactin hotel login using PartialLinkText:
		
//		WebElement x4 = driver.findElement(By.partialLinkText("Forgot"));
//		x4.click();

	}

}
