package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import pageFactory.homePage;
import pageFactory.loginPage;

public class tc3_login {

	public static void main(String[] args) throws InterruptedException
	{
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("http://demowebshop.tricentis.com");
		homePage home=new homePage(driver);
		home.clicklogin();
		loginPage login=new loginPage(driver);
		login.enterUsername("admin");
		login.enterPassword("password");
	    Thread.sleep(2000);
	    driver.quit();


	}

}
