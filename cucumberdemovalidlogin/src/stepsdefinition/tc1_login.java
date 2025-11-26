package stepsdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc1_login {
	WebDriver driver;

	@Given("the user in the Login page")
	public void the_user_in_the_login_page() {
		driver=new EdgeDriver();
		driver.get("https://demowebshop.tricentis.com");
		driver.findElement(By.linkText("Log in")).click();
		
	    
	}
	@When("he enters valid {string} and valid {string}")
	public void he_enters_valid_and_valid(String email, String password) {
		driver.findElement(By.id("Email")).sendKeys(email);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.name("RememberMe")).click();
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
	   
	}
	@Then("the System navigates to home page of the user")
	public void the_system_navigates_to_home_page_of_the_user() {
		System.out.println("The user is logged in to the Home page");
		driver.quit();
	   
	}




}
