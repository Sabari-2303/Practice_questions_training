import org.testng.annotations.Test;

public class tc4_dependsonMethods {
  @Test
  public void login() 
  {
	  System.out.println("login");
  }
  @Test(dependsOnMethods= {"login"})
  public void createOrder() 
  {
	  System.out.println("createOrder");
  }
  @Test(dependsOnMethods= {"createOrder"})
  public void updateOrder() 
  {
	  System.out.println("updateOrder");
  }
  @Test(dependsOnMethods= {"updateOrder"})
  public void deleteOrder() 
  {
	  System.out.println("deleteOrder");
  }
  @Test(dependsOnMethods= {"deleteOrder"})
  public void logout() 
  {
	  System.out.println("Logout");
  }
}
