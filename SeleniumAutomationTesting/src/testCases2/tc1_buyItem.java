package testCases2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import pageObjects2.loginpage;
import pageObjects2.cartspage;
import pageObjects2.productspage;

public class tc1_buyItem {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.saucedemo.com");
		loginpage log=new loginpage(driver);
		log.enterUsername("visual_user");
		log.enterPassword("secret_sauce");
		log.clickLogin();
		productspage product=new productspage(driver);
		product.verifyItemExists("Sauce Labs Backpack");
		product.addToCart("Sauce Labs Backpack");
		cartspage cart=new cartspage(driver);
		cart.clickCheckout();
		cart.enterFirstName("Raja");
		cart.enterLastName("kumar");
		cart.enterZipcode("627011");
		Thread.sleep(2000);
		driver.quit();
		

	}

}
