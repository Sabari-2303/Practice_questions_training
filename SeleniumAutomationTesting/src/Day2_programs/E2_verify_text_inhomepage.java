package Day2_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class E2_verify_text_inhomepage {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("https://blazedemo.com");
		WebElement heading=driver.findElement(By.xpath("//*contains(text(),'Welcome to the Simple Travel Agency!')]"));
		heading.click();
		Thread.sleep(5000);
		driver.quit();

	}

}
