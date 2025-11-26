import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class E1_verifytitle {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver;
		driver=new EdgeDriver();
		String s;
		driver.get("https://www.advantageonlineshopping.com/");
		s=driver.getTitle();
		System.out.println(s);
		Thread.sleep(2000);
		driver.quit();


	}

}
