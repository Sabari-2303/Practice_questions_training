import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class P10_findLinks {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("http://demowebshop.tricentis.com");
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println("Number of Links "+links.size());
		Thread.sleep(2000);
		driver.quit();

	}

}
