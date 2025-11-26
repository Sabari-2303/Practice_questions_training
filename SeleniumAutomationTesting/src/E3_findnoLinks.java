import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class E3_findnoLinks {
	  

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver;
        driver=new EdgeDriver();
        driver.get("https://www.advantageonlineshopping.com");
        Select options=new Select(driver.findElement(By.xpath("//img[@src='../../css/images/Down_arrow.svg']")));
        options.selectByVisibleText("Management Console");
        List<WebElement> links=driver.findElements(By.tagName("a"));
        System.out.println("Number of links"+links.size());
        Thread.sleep(2000);
        driver.quit();
        
	}

}
