package selenium_automation;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SynchronizationExplicitWait {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().pageLoadTimeout(20, TimeUnit.SECONDS);
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		WebDriverWait w = new WebDriverWait(driver, 6);
		
		
		WebElement txtemail=driver.findElement(By.id("email"));
		txtemail.sendKeys("Dineshpatil@gmail.com");
		w.until(ExpectedConditions.visibilityOf(txtemail));
		
		WebElement txtpass=	driver.findElement(By.id("pass"));
		txtpass.sendKeys("dinesh@gmail.com");
		w.until(ExpectedConditions.visibilityOf(txtpass));
		
		w.until(ExpectedConditions.numberOfElementsToBeLessThan(By.tagName("a"), 48));
		w.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.tagName("a"), 40));
		w.until(ExpectedConditions.elementToBeClickable(By.name("login")));
		
		
		
		driver.close();
	}

}
