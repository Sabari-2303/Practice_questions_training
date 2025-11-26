package stepdefinition;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class hooks {
	
	@Before

	@When("User wants to launch browser")
	public void user_wants_to_launch_browser() {
		System.out.println("User wants to launch browser");
	   
	}
	@Then("The System launches the browser")
	public void the_system_launches_the_browser() {
		
		System.out.println("The System launches the browser");
	}

	
	@After

	@When("User wants to close the browser")
	public void user_wants_to_close_the_browser() {
	   System.out.println("User wants to close the browser");
	}
	@Then("The System closes the browser")
	public void the_system_closes_the_browser() {
	   System.out.println("The System closes the browser");
	}





	
	
	
	
	
	
	

}
