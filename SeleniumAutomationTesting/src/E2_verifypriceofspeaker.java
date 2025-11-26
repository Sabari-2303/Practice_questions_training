import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class E2_verifypriceofspeaker {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.advantageonlineshopping.com/");
		driver.findElement(By.id("speakersLink")).click();
		driver.findElement(By.linkText("HP Roar Wireless Speaker")).click();
		WebElement priceRoar=driver.findElement(By.partialLinkText("$84.99"));
		String price=priceRoar.getText();
		if(price.equals("$84.99"))
		{
			System.out.println("Price of Roar Speaker is"+price);
		}
		else
		{
			System.out.println("Price of Roar Speaker is different");
		}
		driver.quit();
		Thread.sleep(2000);
		
		
		
		

	}

}
