import org.testng.annotations.Test;

import com.relevantcodes.extentreports.LogStatus;

public class te1 extends reporter {
  @Test
  public static void f() {
	  logger=extent.startTest("Test1");
	  System.out.println("Test case 1 is running");
	  logger.log(LogStatus.PASS, "Test1 is pass");
	  extent.endTest(logger);
  }
}
