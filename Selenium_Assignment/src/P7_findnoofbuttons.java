import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class P7_findnoofbuttons {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver;
		driver=new EdgeDriver();
		driver.get("https://blazedemo.com");
		driver.findElement(By.className("btn-primary")).click();
		List<WebElement> buttons=driver.findElements(By.className("btn-small"));
		System.out.println("No of Buttons is "+buttons.size());
		Thread.sleep(2000);
		driver.quit();

	}

}
