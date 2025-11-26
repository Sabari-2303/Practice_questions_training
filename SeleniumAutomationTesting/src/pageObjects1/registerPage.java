package pageObjects1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class registerPage 
{

	WebDriver driver;
	WebElement fname,lname,email,password;
	
	public registerPage(WebDriver driver)
	{
		this.driver=driver;
	}
	public void enterFirstname(String s)
	{
		fname=driver.findElement(By.id("Firstname"));
		fname.sendKeys(s);
	}
	public void enterLastname(String s)
	{
		lname=driver.findElement(By.id("Lastname"));
		lname.sendKeys(s);
	}
	public void enterEmail(String s)
	{
		email=driver.findElement(By.id("Email"));
		email.sendKeys(s);
	}
	public void enterPassword(String s)
	{
		password=driver.findElement(By.id("Password"));
		password.sendKeys(s);
	}
	

}
