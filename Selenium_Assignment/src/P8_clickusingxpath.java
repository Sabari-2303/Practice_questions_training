import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class P8_clickusingxpath {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver;
		driver=new EdgeDriver();
		driver.get("https://petstore.octoperf.com");
		driver.findElement(By.xpath("//a[@href='actions/Catalog.action']")).click();
		Thread.sleep(2000);
		driver.quit();
		

  }
}
