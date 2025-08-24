package selenium_automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookSignUp {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.findElement(By.name("firstname")).sendKeys("Dinesh");
		Thread.sleep(2000);
		driver.findElement(By.name("lastname")).sendKeys("patil");
		Thread.sleep(2000);
		driver.findElement(By.id("day")).sendKeys("2");
		Thread.sleep(2000);
		driver.findElement(By.id("month")).sendKeys("July");
		Thread.sleep(2000);
		driver.findElement(By.id("year")).sendKeys("2024");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[type='radio'][value='2']")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("reg_email__")).sendKeys("patildineshQA@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("password_step_input")).sendKeys("patil@5666");
		Thread.sleep(2000);
		driver.close();
	}

}
