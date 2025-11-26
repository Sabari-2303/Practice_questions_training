package stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc1_register {
	
    WebDriver driver;
	@Given("the user in the registration page")
	public void the_user_in_the_registration_page() {
		driver=new EdgeDriver();
		driver.get("https://demowebshop.tricentis.com");
		driver.findElement(By.linkText("Register")).click();
		
	   
	}
	@When("he enters valid {string} and valid {string} and valid {string} and valid {string}")
	public void he_enters_valid_and_valid_and_valid_and_valid(String gender, String fname, String lname, String email) throws InterruptedException {
		if(gender.equals("Male"))
		{
		driver.findElement(By.id("gender-male")).click();
		driver.findElement(By.id("FirstName")).sendKeys(fname);
		driver.findElement(By.id("LastName")).sendKeys(lname);
		driver.findElement(By.id("Email")).sendKeys(email);
		driver.findElement(By.id("Password")).sendKeys("123456");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("123456");
		driver.findElement(By.id("register-button")).click();
		Thread.sleep(2000);
		
	
	   }
	   else
		{
			
			driver.findElement(By.id("gender-female")).click();
			driver.findElement(By.id("FirstName")).sendKeys(fname);
			driver.findElement(By.id("LastName")).sendKeys(lname);
			driver.findElement(By.id("Email")).sendKeys(email);
			driver.findElement(By.id("Password")).sendKeys("123456");
			driver.findElement(By.id("ConfirmPassword")).sendKeys("123456");
			driver.findElement(By.id("register-button")).click();
			Thread.sleep(2000);
		}
			
		}
	@Then("the System navigates to home page of the user")
	public void the_system_navigates_to_home_page_of_the_user() {
	    System.out.println("The registration is completed");
	    driver.quit();
	    
	   
	}




}
