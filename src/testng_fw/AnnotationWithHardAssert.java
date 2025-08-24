package testng_fw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationWithHardAssert {
		
	WebDriver driver;

	@BeforeMethod
	public void lunchApp() {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}

	@Test
	public void testc1() {
		
		boolean emailid = driver.findElement(By.id("email")).isDisplayed();
		boolean password = driver.findElement(By.id("pass")).isDisplayed();
		
		Assert.assertEquals(emailid, true);
		Assert.assertEquals(password, true);
		
		System.out.println(emailid);
		System.out.println(password);
	}
	@Test
	public void testc2() {
		
		boolean emailid = driver.findElement(By.id("email")).isEnabled();
		boolean password = driver.findElement(By.id("pass")).isEnabled();
		
		Assert.assertEquals(emailid, true);
		Assert.assertEquals(password, false);
		
		System.out.println(emailid);
		System.out.println(password);
		
	}
	
	@Test
	public void testc3() {
		driver.findElement(By.id("email")).sendKeys("DineshPatil");
		driver.findElement(By.id("pass")).sendKeys("dinesh@123");
	}
	

	@AfterMethod
	public void closeApp() {
		driver.close();
	}
	
	
}
