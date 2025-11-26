package testCases1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import pageObjects1.homePage;
import pageObjects1.loginPage;

public class tc2_login {

	public static void main(String[] args) throws InterruptedException
	{
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("http://demo.opencart.com");
		homePage home=new homePage(driver);
		home.clickLogin();
		loginPage login=new loginPage(driver);
		login.enterUsername("Rajakumar");
		login.enterPassword("123456");
	    Thread.sleep(2000);
	    driver.quit();


	}

}
