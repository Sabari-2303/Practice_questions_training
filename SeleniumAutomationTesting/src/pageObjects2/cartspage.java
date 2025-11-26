package pageObjects2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class cartspage 
{
	WebDriver driver;
	WebElement checkout,fname,lname,zip;
	public cartspage(WebDriver driver)
	{
		this.driver=driver;
	}
	public void clickCheckout()
	{
		checkout=driver.findElement(By.linkText("Checkout"));
		checkout.click();
	}
	public void enterFirstName(String s)
	{
		fname=driver.findElement(By.id("first-name"));
		fname.sendKeys(s);
	}
	public void enterLastName(String s)
	{
		lname=driver.findElement(By.id("last-name"));
		lname.sendKeys(s);
	}
	public void enterZipcode(String s)
	{
		zip=driver.findElement(By.id("postal-code"));
		fname.sendKeys(s);
	}
	

}
