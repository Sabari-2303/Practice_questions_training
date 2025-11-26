import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import static org.testng.Assert.assertEquals;

import javax.xml.transform.Source;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;

public class P1_annotation {
	WebDriver driver;
  @Test
  public void f() throws InterruptedException {
	  Select source=new Select(driver.findElement(By.name("fromPort")));
	  source.selectByVisibleText("Portland");
	  Select destination=new Select(driver.findElement(By.name("toPort")));
	  source.selectByVisibleText("Cairo");
	  Thread.sleep(2000);
//	  driver.findElement(By.className("btn btn-primary"));
      driver.findElement(By.xpath("input[@value='Find Flights']")).click();
      
      String expTitle="BlazeDemo-reserve";
      String actTitle=driver.getTitle();
      assertEquals(actTitle,expTitle);
  }
  @BeforeTest
  public void beforeTest() {
	  driver=new EdgeDriver();
	  driver.get("http://blazedemo.com");
	  
  }

  @AfterTest
  public void afterTest() {
	  driver.quit();
  }

}
