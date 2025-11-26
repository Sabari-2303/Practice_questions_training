import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class reporter_1 {
	public static ExtentReports extent;
	public static ExtentTest logger;
	
 
  @BeforeSuite
  public void beforeSuite() {
	  extent=new ExtentReports("D:\\Selenium demo\\TestNgDemo\\report2.html",true);
  }

  @AfterSuite
  public void afterSuite() {
	  extent.flush();
	  extent.close();
  }

}
