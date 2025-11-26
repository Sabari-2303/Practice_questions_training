package stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc3_steps {
	WebDriver driver;

	@Given("the user in the HOME page to buy dog")
	public void the_user_in_the_home_page_to_buy_dog() {
		driver=new EdgeDriver();
		driver.get("https://petstore.octoperf.com");
		driver.findElement(By.linkText("Enter the Store")).click();
	   
	}
	@When("he selects enter the store he selects the dog")
	public void he_selects_enter_the_store_he_selects_the_dog() throws InterruptedException {
		driver.findElement(By.xpath("//img[@src='../images/dogs_icon.gif']")).click();
		Thread.sleep(2000);
		
	   
	}
	@Then("he reaches the dog products window")
	public void he_reaches_the_dog_products_window() {
		driver.quit();
	    
	}




}
