import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayedAndIsEnabled {

	public static void main(String[] args) {

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://adactin.com/HotelApp/index.php");
		driver.manage().window().maximize();
		driver.manage().getCookies();

		
		// Continue of LOCATORS:(C3)
		
		//4.Xpath by attribute
		
		//4.1 getAttribute() and getText():
		
		driver.findElement(By.id("username")).sendKeys("vengat16");
		driver.findElement(By.id("password")).sendKeys("Karthick");
		String s = driver.findElement(By.id("username")).getAttribute("value");
		String s1 = driver.findElement(By.id("password")).getAttribute("value");
		System.out.println(s);
		System.out.println(s1);
		
		//4.2 isDisplayed():
		
		boolean display = driver.findElement(By.xpath("//p[text() = 'Welcome to AdactIn Group of Hotels']")).isDisplayed();
		
			if(display == true)
			{
				System.out.println("Displayed");
			}
			else
			{
				System.out.println("Not Displayed");
			}
			
			//4.3 isEnabled:
			
			boolean enable = driver.findElement(By.xpath("//input[@id='username']")).isEnabled();
			if(enable == true)
			{
				System.out.println("Enabled");
			}
			else
			{
				System.out.println("Not Enables");
			}
			

			driver.quit();
	}

}
