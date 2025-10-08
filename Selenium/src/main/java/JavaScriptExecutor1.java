import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutor1 {

	public static void main(String[] args) throws InterruptedException {

		//Java Script to scroll up and down
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.seleniumhq.org/download/");
		JavascriptExecutor j = (JavascriptExecutor) driver;
		//To scroll down
		j.executeScript("window.scrollBy(0,500)");
		Thread.sleep(3000);
		//To scroll up
		j.executeScript("window.scrollBy(0,-500)");
		
		
		//Write a Script to scroll down and scroll up the window upto 50px for 10 times

		
		//To scroll down
		for (int i = 0; i < 10; i++) {
		j.executeScript("window.scrollBy(0,50)");
		Thread.sleep(500);
		}
		Thread.sleep(3000);
		//To scroll up
		for (int i = 0; i < 10; i++) {
		j.executeScript("window.scrollBy(0,-50)");
		Thread.sleep(500);
	}
		
		
		
		
		
		
		
		

}}
