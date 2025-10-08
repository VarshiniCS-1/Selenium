import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClass {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://login.yahoo.com/account/create?specId=yidregsimplified&done=https%3A%2F%2Fwww.yahoo.com");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		Thread.sleep(2000);
		
		//Yahoo registration
		
		driver.findElement(By.name("firstName")).sendKeys("Varshini");
		driver.findElement(By.name("lastName")).sendKeys("C S");
		driver.findElement(By.name("userId")).sendKeys("Varshinivedhacs");
		driver.findElement(By.name("password")).sendKeys("Pammy@1998");
		
		WebElement opt1 = driver.findElement(By.name("mm"));
		
		Select s = new Select(opt1);
		{
			s.selectByVisibleText("April");
		}
		
		
		
		
		
		

	}

}
