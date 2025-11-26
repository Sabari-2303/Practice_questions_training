import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class P9_textdisplayedornot {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver;
		driver=new EdgeDriver();
		driver.get("https://petstore.octoperf.com");
		boolean text=driver.findElement(By.xpath("/html/body/div/h2")).isDisplayed();
		if(text)
		{
			System.out.println("The text  "+"Welcome to JPetstore 6"+"  has been displayed on the Home page");
		}
		else
		{
			System.out.println("The text  "+"Welcome to JPetstore 6"+"  has not been displayed on the Home page");
		}
		Thread.sleep(2000);
		driver.quit();

	}

}
