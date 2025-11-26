package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc2_register {
	

	@Given("the user wants to register")
	public void the_user_wants_to_register() {
	  System.out.println("The user wants to register");
	}
	@When("he enters the username as {string} and password as {string}")
	public void he_enters_the_username_as_and_password_as(String string, String string2) {
		System.out.println("The username of the user is"+string+"The password is"+string2);
	    
	}
	@Then("he reaches the welcome page")
	public void he_reaches_the_welcome_page() {
		System.out.println("The user reaches the welcome page");
	  
	}




}
