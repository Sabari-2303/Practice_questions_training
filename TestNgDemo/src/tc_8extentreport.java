import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import org.testng.annotations.BeforeTest;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterTest;

public class tc_8extentreport {
	ExtentReports extent;
	ExtentTest logger;
  @Test
  public void tc1() {
	  logger=extent.startTest("test1");
	  assertTrue(true);
	  System.out.println("Test 1 is running");
	  logger.log(LogStatus.PASS,"Test1 is pass");
	  extent.endTest(logger);
	  
  }
  @Test
  public void tc2() {
	  logger=extent.startTest("test2");
	  assertTrue(false);
	  System.out.println("Test 2 is running");
	  logger.log(LogStatus.FAIL,"Test2 is pass");
	  extent.endTest(logger);
	  
  }

  @BeforeTest
  public void startTest() {
	  extent=new ExtentReports("D:\\Selenium demo\\TestNgDemo\\report.html",true);
  }

  @AfterTest
  public void endTest() {
	  extent.flush();
	  extent.close();
  }

}
