package stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc1_steps {
	WebDriver driver;
	
	@Given("the user is in the HOME page to buy fish")
	public void the_user_is_in_the_home_page_to_buy_fish() {
	    // Write code here that turns the phrase above into concrete actions
		driver=new EdgeDriver();
		driver.get("https://petstore.octoperf.com");
		driver.findElement(By.linkText("Enter the Store")).click();
		
		
		
//	    throw new io.cucumber.java.PendingException();
	}

	@When("he selects enter the store he selects the fish")
	public void he_selects_enter_the_store_he_selects_the_fish() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		
		driver.findElement(By.xpath("//img[@src='../images/fish_icon.gif']")).click();
		Thread.sleep(2000);
		
	
//	    throw new io.cucumber.java.PendingException();
	}

	@Then("he reaches the fish products window")
	public void he_reaches_the_fish_products_window() {
	    // Write code here that turns the phrase above into concrete actions
		driver.quit();
//	    throw new io.cucumber.java.PendingException();
	}



}
