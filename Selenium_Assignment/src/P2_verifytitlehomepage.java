import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class P2_verifytitlehomepage {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver;
		driver=new EdgeDriver();
		driver.get("https:blazedemo.com");
        WebElement a=driver.findElement(By.xpath("/html/body/div[2]/div/h1"));
		String s=a.getText();
		if(s.equals("Welcome to the Simple Travel Agency!"))
		{
			System.out.println("The title is verified");
		    System.out.println(s);
		    
		}
		else
		{
			System.out.println("The title is not same");
		}

		Thread.sleep(2000);
		driver.quit();
		

	
	}
}
