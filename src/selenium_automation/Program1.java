package selenium_automation;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program1 {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");

		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().pageLoadTimeout(20, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.get("https://o3.openmrs.org/openmrs/spa/home?lang=enn");
		
		driver.manage().window().maximize();
		
		
		WebElement txtuser=	driver.findElement(By.id("username"));
		txtuser.sendKeys("Admin");
		
		WebElement btnbutton=driver.findElement(By.xpath("//button[@type='button']"));
		
		btnbutton.click();
		
		
		driver.close();

	}

}
