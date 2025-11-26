import org.testng.annotations.Test;

import com.relevantcodes.extentreports.LogStatus;

public class te3 extends reporter{
  @Test
  public static void f() {
	  logger=extent.startTest("Test3");
	  System.out.println("Test case 3 is running");
	  logger.log(LogStatus.PASS, "Test3 is pass");
	  extent.endTest(logger);
  }
}
