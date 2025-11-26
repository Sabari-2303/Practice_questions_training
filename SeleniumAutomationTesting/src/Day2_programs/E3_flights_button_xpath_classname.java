package Day2_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class E3_flights_button_xpath_classname {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("https://blazedemo.com");
		WebElement findflights=driver.findElement(By.className("btn btn-primary"));
		findflights.click();
//		driver.findElement(By.xpath("/html/body/div[3]/form/div/input")).click();
		Thread.sleep(5000);
		driver.quit();
		
		
		

	}

}
