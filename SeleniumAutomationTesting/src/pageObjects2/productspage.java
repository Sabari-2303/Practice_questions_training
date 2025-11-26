package pageObjects2;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class productspage
{
	WebDriver driver;
	WebElement productname,add;
	public productspage(WebDriver driver)
	{
		this.driver=driver;
	}
	public void verifyItemExists(String pname)
	{
		List<WebElement>productname=driver.findElements(By.className("inventory_item_name"));
		for(WebElement p:productname)
		{
			if(p.getText().equals(pname))
			{
				System.out.println("The product exists in the website");
				return;
			}
			else
			{
				System.out.println("The product does not exists");
			}
		}
		
	}
	 public void addToCart(String pname) {
	        // Locate all product elements (adjust locator to your site)
//	        List<WebElement> products = driver.findElements(By.className("inventory_item_name"));

	        boolean productFound = true;

//	        for (WebElement product : products) {
	            String name = driver.findElement(By.linkText("pname")).getText();

	            if (name.equalsIgnoreCase(pname)) {
	                productFound = true;
	                // Click "Add to Cart" button inside this product block
	                add=driver.findElement(By.linkText("Add to cart"));
	                System.out.println(pname + " added to cart successfully!");
	                
	            }
//	        }

	        if (!productFound) {
	            System.out.println("Product does not exist in Page Object model");
	        }
	    }
	}
//	public void addToCart(String pname)
//	{
//		
//		add=driver.findElement(By.linkText("Add to cart"));
//		List<WebElement>productname=driver.findElements(By.className("inventory_item_name"));
//		for(WebElement p:productname)
//		{
//			if(p.getText().equals(pname))
//			{
//				((WebElement) productname).click();
//				add.click();
//			}
//			else
//			{
//				System.out.println("The product does not exists");
//			}
//		}
//		
//	}
	


