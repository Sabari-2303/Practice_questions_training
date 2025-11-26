import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.relevantcodes.extentreports.LogStatus;

public class tc2 extends reporter{
  @Test
  public void f() {
	  logger=extent.startTest("Test2");
	  System.out.println("Test case 2 is running");
	  logger.log(LogStatus.FAIL, "Test2 is fail");
	  assertTrue(false);
  }
}
