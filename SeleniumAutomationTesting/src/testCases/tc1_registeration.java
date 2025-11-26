package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import pageObjects.homepage;
import pageObjects.registerPage;

public class tc1_registeration {

	public static void main(String[] args) throws InterruptedException
	{
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("http://demowebshop.tricentis.com");
		homepage home=new homepage(driver);
		home.clickRegister();
		registerPage register=new registerPage(driver);
		register.enterFirstname("Sample firstname");
		register.enterLastname("sample lastname");
	    Thread.sleep(2000);
	    driver.quit();

	}

}
