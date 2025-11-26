package stepscondition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc1_steps {

@Given("I am new user")
public void i_am_new_user() {
   System.out.println("It am a new User");
}

@When("I test")
public void i_test() {
	System.out.println("I test");
   
}

@Then("It is working")
public void it_is_working() {
	System.out.println("It is working");
   
}

}
