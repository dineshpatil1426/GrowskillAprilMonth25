package testng_fw;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AnnotationWithBeforeClass {

WebDriver driver;
	
	@BeforeClass
	public void lunchApp() {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().timeouts().pageLoadTimeout(20, TimeUnit.SECONDS);
		//driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		System.out.println("beofore Class");
	}

	@Test
	public void testc1() {
		
		boolean emailid = driver.findElement(By.id("email")).isDisplayed();
		boolean password = driver.findElement(By.id("pass")).isDisplayed();
		if(emailid && password) {
			System.out.println("pass");
		}else {
			System.out.println("Fail");
		}
	}
	@Test
	public void testc2() {
		
		boolean emailid = driver.findElement(By.id("email")).isEnabled();
		boolean password = driver.findElement(By.id("pass")).isEnabled();
		
		if(emailid && password) {
			System.out.println("pass");
		}else {
			System.out.println("Fail");
		}
	}
	
	@Test
	public void testc3() {
		
		
	WebElement txtemail=driver.findElement(By.id("email"));
	
	WebDriverWait wait = new WebDriverWait(driver, 20);
	wait.until(ExpectedConditions.visibilityOf(txtemail));
	txtemail.sendKeys("DineshPatil");
	
	WebElement txtpassword=	driver.findElement(By.id("pass"));
	wait.until(ExpectedConditions.visibilityOf(txtpassword));
	txtpassword.sendKeys("dinesh@123");
		
	}
	

	@AfterClass
	public void closeApp() {
		System.out.println("After Class");
		driver.close();
	}
}
