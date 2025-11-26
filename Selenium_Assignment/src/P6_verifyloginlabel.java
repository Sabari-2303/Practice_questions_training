import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class P6_verifyloginlabel {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver;
		driver=new EdgeDriver();
		driver.get("https://blazedemo.com");
		driver.findElement(By.linkText("home")).click();
		driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
		driver.findElement(By.id("password")).sendKeys("123456");
		driver.findElement(By.name("remember")).click();
		driver.findElement(By.className("btn-primary")).click();
		Thread.sleep(2000);
		driver.quit();
		
		

	}

}
