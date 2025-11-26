package stepdefinition;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc3_validsearch {
	
	@Before
	public void launchlogin()
	{
		System.out.println("Launch the Browser");
	}
	

	@Given("the user in the home page for searching valid product available")
	public void the_user_in_the_home_page_for_searching_valid_product_available() {
		System.out.println("the user in the home page for searching valid product available");
	}
	@When("he enter the valid details and submits the button")
	public void he_enter_the_valid_details_and_submits_the_button() {
		System.out.println("he enter the valid details and submits the button");
	}
	@Then("System displays the product info as the product is available")
	public void system_displays_the_product_info_as_the_product_is_available() {
		System.out.println("System displays the product info as the product is available");
	   
	}





	@After
	public void closeBrowser()
	{
		System.out.println("Close the browser");
	}

	







}
