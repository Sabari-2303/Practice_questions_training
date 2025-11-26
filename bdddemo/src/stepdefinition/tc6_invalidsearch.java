package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc6_invalidsearch {
	
	@Given("the user in the home page for searching invalid product available")
	public void the_user_in_the_home_page_for_searching_invalid_product_available() {
		System.out.println("the user in the home page for searching invalid product available");
	   
	}
	@When("he enter the invalid details and submits the button")
	public void he_enter_the_invalid_details_and_submits_the_button() {
		System.out.println("he enter the invalid details and submits the button");
	    
	}
	@Then("System displays the message as invalid product as the product is not available")
	public void system_displays_the_message_as_invalid_product_as_the_product_is_not_available() {
		System.out.println("System displays the message as invalid product as the product is not available");
	    
	}






}
