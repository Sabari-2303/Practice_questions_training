package Day2_programs;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class P7_Bycss {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("https://demowebshop.tricentis.com");
		driver.findElement(By.linkText("Register")).click();
		WebElement email=driver.findElement(By.cssSelector("input#Email"));
		//If input value is same as class name
		
		
		//Generate random number if needed
		Random random=new Random();
		int randomNumber=random.nextInt(1000);
		String username="tester";
		email.sendKeys(username+randomNumber+"@gmail.com");
//		email.sendKeys("tester1@test.com");
		
		Thread.sleep(5000);
		driver.quit();

	}

}
