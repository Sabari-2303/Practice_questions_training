import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class P4_destinationofbeach {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver;
		driver=new EdgeDriver();
		driver.get("https://blazedemo.com");
		driver.findElement(By.partialLinkText("destination")).click();
		Thread.sleep(2000);
		driver.quit();

	}

}
