package Day2_programs;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import com.google.common.io.Files;

public class P12_screenshot_separate {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.get("https://demowebshop.tricentis.com");
		WebElement register=driver.findElement(By.linkText("Register"));
		File registering=register.getScreenshotAs(OutputType.FILE);
		File destinationing=new File("D:\\Selenium demo\\SeleniumAutomationTesting\\src\\Test results\\register.jpeg");
		Files.copy(registering,destinationing);
		driver.quit();

	}

}
