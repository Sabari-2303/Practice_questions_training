import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.DataProvider;

public class P5_dataprovider {
  @Test(dataProvider = "dp")
  public void f(String fromcity, String tocity) throws InterruptedException {
	  WebDriver driver=new EdgeDriver();
	  driver.get("http://www.blazedemo.com");
	  Select source=new Select(driver.findElement(By.name("fromPort")));
	  source.selectByVisibleText(fromcity);
	  Select destination=new Select(driver.findElement(By.name("toPort")));
	  destination.selectByVisibleText(tocity);
	  Thread.sleep(2000);
	  driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
//	  driver.findElement(By.className("btn btn-primary")).click();
	  Thread.sleep(2000);
	  driver.quit();
  }

  @DataProvider
  public Object[][] dp() {
    return new Object[][] {
      new Object[] {"Paris", "Berlin"},
      new Object[] {"Boston", "Rome"},
      new Object[] {"Portland", "New York"}
    };
  }
}


