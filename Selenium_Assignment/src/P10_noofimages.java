import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class P10_noofimages {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver;
		driver=new EdgeDriver();
		driver.get("https://petstore.octoperf.com");
		driver.findElement(By.linkText("Enter the Store")).click();
		driver.findElement(By.id("MainImageContent"));
		List<WebElement> images=driver.findElements(By.tagName("img"));
		System.out.println("The number of images in the MainImageContent is "+images.size());
		Thread.sleep(2000);
		driver.quit();

	}

}
