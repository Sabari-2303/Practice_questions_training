package stepconditions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class tc1_search {
	WebDriver driver;

	
	@Given("he enters the {string} to search and submits")
	public void he_enters_the_to_search_and_submits(String string) {
		driver=new EdgeDriver();
		driver.get("https://www.google.com");
		driver.findElement(By.name("q")).sendKeys(string);
	    
	   
	}
	@Then("the user clicks the first link")
	public void the_user_clicks_the_first_link() throws InterruptedException {
		 driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
		 Thread.sleep(2000);
		 driver.quit();
	    
	}



}
