package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import pageObjects.homepage;
import pageObjects.loginpage;
import pageObjects.registerPage;

public class tc2_login {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("http://demowebshop.tricentis.com");
		homepage home=new homepage(driver);
		home.clickLogin();
		loginpage login=new loginpage(driver);
		login.enterUsername("Sample Username");
		login.enterPassword("123456");
	    Thread.sleep(2000);
	    driver.quit();

	}

}
