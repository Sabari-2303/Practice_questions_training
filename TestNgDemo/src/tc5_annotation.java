import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class tc5_annotation {
 
  @Test
  public void tc1() {
	  System.out.println("Test1");
  }
  @Test
  public void tc2() {
	  System.out.println("Test2");
  }
  
  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("BeforeMethod");
	  
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("AfterMethod");
  }

}
