package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc1_steps {
	@Given("the user in the login page")
	public void the_user_in_the_login_page() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("The user is in the login page");
	    //throw new io.cucumber.java.PendingException();
	}

	@When("he enter the valid details")
	public void he_enter_the_valid_details() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("The user enters the valid username");
		System.out.println("The user enters the valid Password");
		
	    //throw new io.cucumber.java.PendingException();
	}

	@Then("he reaches the HOME page")
	public void he_reaches_the_home_page() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("The user reaches the Home page");
	    //throw new io.cucumber.java.PendingException();
	}
	 


	

	@When("he enters the valid details in the login page")
	public void he_enters_the_valid_details_in_the_login_page() {
	   System.out.println("he enters the valid details in the login page");
	}
	@Then("the System enters the home page and user is logged in")
	public void the_system_enters_the_home_page_and_user_is_logged_in() {
	   System.out.println("the System enters the home page and user is logged in");
	}

	

	@When("he enters the invalid details in the login page")
	public void he_enters_the_invalid_details_in_the_login_page() {
		System.out.println("he enters the invalid details in the login page");
	    
	}
	@Then("the System enters the error page and the user is not logged in")
	public void the_system_enters_the_error_page_and_the_user_is_not_logged_in() {
		System.out.println("the System enters the error page and the user is not logged in");
	    
	}






}
