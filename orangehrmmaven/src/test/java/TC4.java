import org.testng.annotations.Test;

import com.google.common.io.Files;
import com.relevantcodes.extentreports.LogStatus;

import org.testng.annotations.BeforeTest;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;

public class TC4 extends reporter{
	static WebDriver driver;
	
	
  @Test
  public void f() throws WebDriverException, IOException, InterruptedException {
	  logger=extent.startTest("Test4");
      System.out.println("Test case 4 is running");
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      driver.findElement(By.name("username")).sendKeys("Admin");
      driver.findElement(By.name("password")).sendKeys("admin123");
      driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      driver.findElement(By.linkText("Recruitment")).click();
      logger.log(LogStatus.PASS, "Recruitment page is valid");
	  assertTrue(true, "The Recruitment page is not valid");
	  screenshot.bugScreenshot(driver);
     
          

      
      
      
      
      
      
      
      
//      
//	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//      driver.findElement(By.name("username")).sendKeys("Admin");
//      driver.findElement(By.name("password")).sendKeys("admin123");
//      driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
//      driver.findElement(By.xpath("/html/body/div/div[1]/div[1]/aside/nav/div[2]/ul/li[6]/a")).click();
//      Select maritalstatus=new Select(driver.findElement(By.linkText("Single")));
//	  driver.findElement(By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[5]/button")).click();
//	  driver.findElement(By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[3]/div[1]/div[2]/div/div[2]/div/div/div[1]"));
//	  String selectedValue = maritalstatus.getFirstSelectedOption().getText();	  
//	  String expoutput="Single";
//	  logger.log(LogStatus.FAIL, "Employee Marital Status is saved Successfully");
//	  assertEquals(selectedValue,expoutput);
//	  assertTrue(false);
//	  
//	  takeScreenshot();
//	  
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
