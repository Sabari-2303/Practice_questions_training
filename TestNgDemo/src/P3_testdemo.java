import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class P3_testdemo {
	WebDriver driver;

  @Test
  public void selectFish() throws InterruptedException {
	  System.out.println("Fish Test is running");
	  driver.findElement(By.xpath("//img[@src='../images/fish_icon.gif']")).click();
	  Thread.sleep(2000);
	  driver.findElement(By.linkText("FI-SW-01")).click();
  }
  @Test
  public void selectDog() throws InterruptedException {
	  System.out.println("Dog Test is running");
	  driver.findElement(By.xpath("//img[@src='../images/dogs_icon.gif']")).click();
	  Thread.sleep(2000);
	  driver.findElement(By.linkText("K9-BD-01")).click();
  }
  @BeforeMethod
  public void beforeMethod() {
	  WebElement enter;
	  driver.get("https://petstore.octoperf.com");
	  enter=driver.findElement(By.linkText("Enter the Store"));
	  enter.click();
	  System.out.println("Test started");
	  
	  
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("Test execution is over");
  }

  @BeforeTest
  public void beforeTest() {
	  driver=new EdgeDriver();
	  System.out.println("Browser Launched");
  }

  @AfterTest
  public void afterTest() {
	  driver.quit();
	  System.out.println("Test Ended");
  }

}
