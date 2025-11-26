package Day2_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class E5_login_page_checkboxnotselected {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("https://blazedemo.com");
		WebElement Home=driver.findElement(By.linkText("home"));
		Home.click();
		WebElement rememberme=driver.findElement(By.xpath("//*[not contains(name(),'remember')]"));
		if(rememberme.isSelected())
		{
			rememberme.click();
		}
		Thread.sleep(2000);
		driver.quit();

	}

}
