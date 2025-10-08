import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ErrorChecking {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		
		//ERROR CHECKING
		
		Thread.sleep(2000);
		Object Title = driver.getTitle();
		System.out.println(Title);
		if (Title.equals("Facebook – log in or sign up"))
		{
			System.out.println("You are in right screen");
		}
		else
		{
			System.out.println("OOPS!, You are not in right screen ");
		}
		driver.findElement(By.id("email")).sendKeys("123");
		driver.findElement(By.name("pass")).sendKeys("vengat@123445");
		driver.findElement(By.name("login")).click();
		Thread.sleep(5000);
		boolean text = driver.findElement(By.xpath("//div[text() = 'Wrong credentials']")).isDisplayed();
		String error = driver.findElement(By.xpath("//div[text() = 'Invalid username or password']")).getText();
		
		if (text == true)
		{
			System.out.println("The Error is: "+error);
		}
		
		else
		{
			System.out.println("No Error, Go Ahead!!");
		}
		driver.quit();
	}

}
