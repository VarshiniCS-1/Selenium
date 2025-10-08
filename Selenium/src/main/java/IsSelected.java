import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelected {

	public static void main(String[] args) {


		//4.4 isSelected:
		ChromeDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/varshini.cs/OneDrive%20-%20Marlabs%20Inc/Desktop/html1.html");
		driver.findElement(By.xpath("//option[text()='Saab']")).click();
		boolean logo = driver.findElement(By.xpath("//option[text()='Saab']")).isSelected();
		if (logo == true) {
		System.out.println("button is selected");
		} else {
		System.out.println("not selected");
		}
		



	}

}
