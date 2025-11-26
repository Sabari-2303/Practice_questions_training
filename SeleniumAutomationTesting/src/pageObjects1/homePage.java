package pageObjects1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class homePage {
	WebDriver driver;
	WebElement signup,signin;
	public homePage(WebDriver driver)
	{
		this.driver=driver;
	}
	public void clickSignup()
	{
		signup=driver.findElement(By.linkText("Sign Up"));
		signup.click();
	}
	public void clickSignin()
	{
		signin=driver.findElement(By.linkText("Sign In"));
		signin.click();
	}
	

}
