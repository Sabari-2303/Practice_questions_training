package Day2_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class E4_destination_of_week_partial_linktext {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("https://blazedemo.com");
		Thread.sleep(2000);
		WebElement destination=driver.findElement(By.partialLinkText("destination"));
		destination.click();
		Thread.sleep(5000);
		driver.quit();

	}

}
