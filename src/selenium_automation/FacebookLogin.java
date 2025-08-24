package selenium_automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLogin {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.findElement(By.id("email")).sendKeys("Dineshpatil@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("pass")).sendKeys("dinesh@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("email")).clear();
		Thread.sleep(2000);
		driver.findElement(By.id("pass")).clear();
		Thread.sleep(2000);
		driver.findElement(By.id("email")).sendKeys("Dineshpatil@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("pass")).sendKeys("dinesh@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.name("login")).click();
		Thread.sleep(4000);
		//driver.close();
		
		
	}

}
