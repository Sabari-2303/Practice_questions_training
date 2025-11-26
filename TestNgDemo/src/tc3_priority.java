import org.testng.annotations.Test;
public class tc3_priority {
	@Test(priority=1)
	public void login()
	{
		System.out.println("Login");
	}
	@Test(priority=2)
	public void creatorder()
	{
		System.out.println("Creating Order");
	}
	@Test(priority=3)
	public void logout()
	{
		System.out.println("Logout");
	}

}
