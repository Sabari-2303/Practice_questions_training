package Day2_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class E1_departure_city_name_xpath {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("https://blazedemo.com");
		WebElement departurecity=driver.findElement(By.name("fromPort"));
//        Thread.sleep(2000);
		Select select=new Select(departurecity);
		select.selectByVisibleText("Portland");
//		WebElement departcity=driver.findElement(By.xpath("//select[@name='fromPort']"));
//		Select select=new Select(departcity);
//		select.selectByVisibleText("Portland");
		Thread.sleep(5000);
		driver.quit();
		
		

	}

}
