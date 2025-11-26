import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class P5_checkboxnotselected {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver;
		driver=new EdgeDriver();
		driver.get("https://blazedemo.com");
		driver.findElement(By.linkText("home")).click();
		WebElement rememberme=driver.findElement(By.name("remember"));
		System.out.println("The Rememberme checkbox is unselected");
		if(rememberme.isSelected())
		{
			rememberme.click();
			
		}
		Thread.sleep(2000);
		driver.quit();
	}

}
