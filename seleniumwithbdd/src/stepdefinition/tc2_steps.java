package stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class tc2_steps {
	WebDriver driver;
	@Given("the user in the HOME page to buy cat")
	public void the_user_in_the_home_page_to_buy_cat() {
		driver=new EdgeDriver();
		driver.get("https://petstore.octoperf.com");
		driver.findElement(By.linkText("Enter the Store")).click();
	    
	}
	@When("he selects enter the store he selects the cats")
	public void he_selects_enter_the_store_he_selects_the_cats() throws InterruptedException {
		driver.findElement(By.xpath("//img[@src='../images/cats_icon.gif']")).click();
		Thread.sleep(2000);
	    
	}
	@Then("he reaches the cats products window")
	public void he_reaches_the_cats_products_window() {
		driver.quit();
	    
	}




}
