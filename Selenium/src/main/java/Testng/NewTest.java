package Testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class NewTest {
	WebDriver driver;
	
	  @BeforeClass
	  public void setup()
	  {
		  driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.manage().deleteAllCookies();
		  driver.get("https://facebook.com");
	  }
		
	  @Test
	  public void validation() 
	  {
		  driver.findElement(By.id("email")).sendKeys("Test");
		  driver.findElement(By.id("pass")).sendKeys("pass");
		  driver.findElement(By.name("login")).click();
	 }
	  @AfterClass
	  public void close()
	  {
		  driver.quit();
	  }
}
