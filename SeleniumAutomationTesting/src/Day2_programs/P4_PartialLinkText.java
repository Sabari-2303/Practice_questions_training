package Day2_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class P4_PartialLinkText {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("https://demowebshop.tricentis.com");
		Thread.sleep(2000);
		WebElement shopping=driver.findElement(By.partialLinkText("Shopping"));
		shopping.click();
		Thread.sleep(5000);
		driver.quit();

	}

}
