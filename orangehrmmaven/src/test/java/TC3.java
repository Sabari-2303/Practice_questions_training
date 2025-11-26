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

public class TC3 extends reporter {
	static WebDriver driver;
	
	
  @Test
  public void f() throws WebDriverException, IOException, InterruptedException {
	  logger=extent.startTest("Test3");
	  System.out.println("Test case 3 is running");
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.findElement(By.name("username")).sendKeys("Admin");
	  driver.findElement(By.name("password")).sendKeys("admin123");
	  driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
	  driver.findElement(By.xpath("/html/body/div/div[1]/div[1]/aside/nav/div[2]/ul/li[6]/a")).click();
	  driver.findElement(By.name("firstName")).sendKeys("John");
	  driver.findElement(By.name("middleName")).sendKeys("Dee");
      driver.findElement(By.name("lastName")).sendKeys("Sam");
      driver.findElement(By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[5]/button")).click();
	  WebElement personalDetailsHeader = driver.findElement(By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/h6"));
	  logger.log(LogStatus.PASS, "Employee details are saved Successfully");
	  assertTrue(personalDetailsHeader.isDisplayed(), "Employee details not saved/displayed!");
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
