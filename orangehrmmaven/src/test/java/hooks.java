import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class hooks {
	
	public static WebDriver driver;
	
	 @BeforeTest
	  public void beforeTest() {
		  driver=new EdgeDriver();
		  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  }

	  @AfterTest
	  public void afterTest() {
		  driver.quit();
	  }

}
