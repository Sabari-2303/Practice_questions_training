package Day2_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class P2_Byname_locator {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("https://demowebshop.tricentis.com");
		WebElement search=driver.findElement(By.name("NewsletterEmail"));
		search.sendKeys("dummy items");
		WebElement subscribe=driver.findElement(By.id("newsletter-subscribe-button"));
		subscribe.click();
		Thread.sleep(2000);
		driver.quit();
		
	}

}
