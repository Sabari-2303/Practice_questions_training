package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class tc4_multiplelogin {
	
	@Given("the user in the login window")
	public void the_user_in_the_login_window() {
	    System.out.println("Welcome");
	}
	@When("he enters valid {string} and valid {string}")
	public void he_enters_valid_and_valid(String uname, String pass) {
		System.out.println("The username is "+uname);
		System.out.println("The password is "+pass);
	   
	}




}
