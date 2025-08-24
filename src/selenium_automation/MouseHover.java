package selenium_automation;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.naukri.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		
		WebElement compan= driver.findElement(By.xpath("(//*[text()='Companies'])[1]"));
		Thread.sleep(2000);
		
		Actions a = new  Actions(driver);
		a.moveToElement(compan).perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//*[text()='MNC'])[1]")).click();
		Thread.sleep(2000);
		a.sendKeys(Keys.CONTROL+"t").perform();
		
		//driver.close();
		
		
	}

}
