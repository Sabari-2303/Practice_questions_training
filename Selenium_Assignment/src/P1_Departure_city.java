import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class P1_Departure_city {
	

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver;
		driver=new EdgeDriver();
		driver.get("https:blazedemo.com");
		Select fromport=new Select(driver.findElement(By.name("fromPort")));
		fromport.selectByIndex(2);
		Select fromport1=new Select(driver.findElement(By.xpath("//select[@name='fromPort']")));
        fromport1.selectByVisibleText("Portland");
		Thread.sleep(2000);
		driver.quit();
	}

}
