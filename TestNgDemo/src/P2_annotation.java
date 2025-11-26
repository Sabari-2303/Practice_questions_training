import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class P2_annotation {
 WebDriver driver;
  @Test
  public void tc1_register() throws InterruptedException {
	  driver.findElement(By.linkText("Register")).click();
	  driver.findElement(By.id("FirstName")).sendKeys("abc");
	  driver.findElement(By.id("LastName")).sendKeys("def");
	  Thread.sleep(2000);
	  System.out.println("The Registration is running");
	  
  }
  @Test
  public void tc2_login() throws InterruptedException {
	  driver.findElement(By.linkText("Log in")).click();
	  driver.findElement(By.id("Email")).sendKeys("user1");
	  driver.findElement(By.id("Password")).sendKeys("user2");
	  Thread.sleep(2000);
	  System.out.println("The Login is running");
	  
	  
	  
  }
  
  @BeforeMethod
  public void beforeMethod() {
	  driver.get("http://demowebshop.tricentis.com");
	  System.out.println("Test is started");
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("Test is ended");
	  
  }

  @BeforeTest
  public void beforeTest() {
	  driver=new EdgeDriver();
  }

  @AfterTest
  public void afterTest() {
	  driver.quit();
  }

}
