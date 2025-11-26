package Day2_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class P1_byid_locatoers {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("https://demowebshop.tricentis.com");
		WebElement search=driver.findElement(By.id("Small-searchterms"));
		search.sendKeys("dummy items");
		WebElement searchbtn=driver.findElement(By.xpath("//input[@value='Search']"));
		searchbtn.click();
		Thread.sleep(2000);
		driver.quit();
		
		

	}

}
