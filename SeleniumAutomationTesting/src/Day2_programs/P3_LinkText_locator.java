package Day2_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class P3_LinkText_locator {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.google.com");
		WebElement about=driver.findElement(By.linkText("About"));
		about.click();
		Thread.sleep(5000);
		driver.quit();

	}

}
