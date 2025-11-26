package Day4_programs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class P5_implicitwait {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub

		WebDriver driver=new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Used to wait for the system to find the register and implicit wait cannot be 
		//given in middle
		
		driver.get("http://demowebshop.tricentis.com");
		driver.findElement(By.linkText("Register123")).click();
		driver.findElement(By.id("FirstName")).sendKeys("abc");
		driver.findElement(By.id("LastName")).sendKeys("def");
		driver.quit();

	}

}
