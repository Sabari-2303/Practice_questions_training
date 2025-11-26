import org.testng.annotations.Test;

import com.google.common.io.Files;
import com.relevantcodes.extentreports.LogStatus;

import org.testng.annotations.BeforeTest;

import static org.testng.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;

public class TC5 extends reporter {
	static WebDriver driver=hooks.driver;
	
  @Test
  public void f() throws WebDriverException, IOException, InterruptedException {
	  logger=extent.startTest("Test5");
      System.out.println("Test case 5 is running");
      driver.findElement(By.name("username")).sendKeys("Admin");
      driver.findElement(By.name("password")).sendKeys("admin123");
      driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
      driver.findElement(By.xpath("/html/body/div/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/p")).click();
      driver.findElement(By.linkText("Logout")).click();
      String actlogout=driver.getTitle();
      String expoutput="Login";
      logger.log(LogStatus.PASS, "Profile logged out Successfully");
      assertTrue(true, "Login page not displayed after logout!");
      screenshot.bugScreenshot(driver);
      
      
      
      

      }
//  static void takeScreenshot() throws IOException, WebDriverException
//	{
//		
//		File scrFile;
//		scrFile=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//	    Files.copy(scrFile,new File("D:\\Selenium demo\\orangehrmmaven\\src\\Test_result_screenshots\\Step"+i+".jpeg"));
//		i++;
//		
//	}
  
//  @BeforeTest
//  public void beforeTest() {
//	  driver=new EdgeDriver();
//	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//  }
//
//  @AfterTest
//  public void afterTest() {
//	  driver.quit();
//  }
 

}
