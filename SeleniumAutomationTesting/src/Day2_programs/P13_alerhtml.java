package Day2_programs;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class P13_alerhtml {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver;
		driver=new EdgeDriver();
		driver.get("file:///D:/alert.html");
		driver.findElement(By.id("b1")).click();
		Thread.sleep(5000);
		Alert alert=driver.switchTo().alert();
		System.out.println("Popout message "+alert.getText());
		alert.accept();
		Thread.sleep(5000);
		driver.quit();

	}

}
