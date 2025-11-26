import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;

public class tc1_BuyFish {
	WebDriver driver;
	
  @Test
  public void f() {
	  driver.findElement(By.linkText("Enter the Store")).click();
	  driver.findElement(By.xpath("//img[@src='../images/fish_icon.gif']")).click();
	  boolean act=driver.findElement(By.xpath("/html/body/div[2]/div[2]/h2")).isDisplayed();
	  boolean exp=true;
	  assertEquals(act,exp);
	  
	  
  }
  @BeforeTest
  public void beforeTest() 
  {
	  driver=new EdgeDriver();
	  driver.get("https://petstore.octoperf.com");
  }

  @AfterTest
  public void afterTest() {
	  driver.quit();
	  
  }

}
