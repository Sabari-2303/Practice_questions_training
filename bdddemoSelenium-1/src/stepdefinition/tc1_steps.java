package stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc1_steps {
	WebDriver driver;
	
	@Given("the user in the login page")
	public void the_user_in_the_login_page() {
		driver=new EdgeDriver();
		driver.get("https://demowebshop.tricentis.com");
		driver.findElement(By.linkText("Log in")).click();
		
	   
	}
	@When("he enter the valid details")
	public void he_enter_the_valid_details() {
		driver.findElement(By.id("Email")).sendKeys("abc@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("123456");;
		
		
	    
	}
	@Then("he reaches the HOME page")
	public void he_reaches_the_home_page() {
		driver.quit();
	    
	}




}
