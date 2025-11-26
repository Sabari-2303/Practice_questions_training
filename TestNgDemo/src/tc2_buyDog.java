import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.LogStatus;

public class tc2_buyDog extends reporter_1{
	
  @Test
  public void f() {
	  WebDriver driver=new EdgeDriver();
	  WebElement qty;
	  
	  driver.get("https://petstore.octoperf.com");
	  driver.findElement(By.linkText("Enter the Store")).click();
	  driver.findElement(By.xpath("//img[@src='../images/dogs_icon.gif']")).click();
	  driver.findElement(By.linkText("K9-BD-01")).click();
	  driver.findElement(By.linkText("Add to Cart")).click();
	  qty=driver.findElement(By.name("EST-6"));
	  qty.sendKeys("0");
	
	  String actoutput=qty.getAttribute("value");
	  String expoutput="10";
	  assertEquals(actoutput,expoutput);
	  
	  logger=extent.startTest("Test2");
	  System.out.println("Test case 2 is running");
	  logger.log(LogStatus.PASS, "Test2 is pass");
	  extent.endTest(logger);
  }
}
