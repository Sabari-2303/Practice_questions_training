import org.testng.annotations.Test;


import com.relevantcodes.extentreports.LogStatus;

import org.testng.annotations.BeforeTest;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;

public class TC1 extends reporter {
	static WebDriver driver;
	
  @Test
  public void f() throws InterruptedException, WebDriverException, IOException{
	          logger=extent.startTest("Test1");
	          System.out.println("Test case 1 is running");
	          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  		  driver.findElement(By.name("username")).sendKeys("Admin");
	          driver.findElement(By.name("password")).sendKeys("admin123");
	          driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
	         
	        
	        try {
	           
	            boolean actdashboard =driver.findElement(By.linkText("Dashboard")).isDisplayed();
	            boolean expdashboard=true;
	            assertEquals(actdashboard,expdashboard);
	            logger.log(LogStatus.PASS, "Login is Successfull");
	      	    assertTrue(true);
	      	    screenshot.bugScreenshot(driver);
	           
	        } catch (AssertionError e) {
	        	logger.log(LogStatus.FAIL, "Login is Unsuccessfull");
	      	    assertTrue(false);
	      	    screenshot.bugScreenshot(driver);
	        	
	            
	        }
	       
	        
	    }
//  static void takeScreenshot() throws IOException, WebDriverException
//	{
//		
//	    File scrFile;
//		scrFile=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//	    Files.copy(scrFile,new File("D:\\Selenium demo\\orangehrmmaven\\src\\Test_result_screenshots\\Step"+i+".jpeg"));
//		i++;
//		
//	}
//	
//	
	 
  
  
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
