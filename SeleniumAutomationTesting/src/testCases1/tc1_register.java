package testCases1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;


import pageObjects1.registerPage;
import pageObjects1.homePage;

public class tc1_register {

	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("http://demo.opencart.com");
		homePage home=new homePage(driver);
		home.clickRegister();
		registerPage register=new registerPage(driver);
		register.enterFirstname("Sabari");
		register.enterLastname("Sundar A R");
		register.enterEmail("saba@gmail.com");
		register.enterPassword("12345678");
	    Thread.sleep(2000);
	    driver.quit();


	}

}
