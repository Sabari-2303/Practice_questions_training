package stepdefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class test {
	

	@When("The user wants to test positive")
	public void the_user_wants_to_test_positive() {
	   System.out.println("The user wants to test positive");
	}
	@Then("The System tests positively")
	public void the_system_tests_positively() {
	    System.out.println("The System tests positively");
	}

	

	@When("The user wants to test negative")
	public void the_user_wants_to_test_negative() {
	    System.out.println("The user wants to test negative");
	}
	@Then("The System tests negatively")
	public void the_system_tests_negatively() {
	   System.out.println("The System tests negatively");
	}






	

}
