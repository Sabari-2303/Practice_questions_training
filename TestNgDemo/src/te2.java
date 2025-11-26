import org.testng.annotations.Test;

import com.relevantcodes.extentreports.LogStatus;

public class te2 extends reporter {
  @Test
  public static void f() {
	  
	  logger=extent.startTest("Test2");
	  System.out.println("Test case 2 is running");
	  logger.log(LogStatus.PASS, "Test2 is pass");
	  extent.endTest(logger);
}
}