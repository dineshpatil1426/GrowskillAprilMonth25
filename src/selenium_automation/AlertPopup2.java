package selenium_automation;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPopup2 {

	public static void main(String[] args) throws Exception {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://web-locators-static-site-qa.vercel.app/Alerts");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[text()='Show Alert']")).click();
		Thread.sleep(2000);
		Alert a=driver.switchTo().alert();
		Thread.sleep(1000);
		a.dismiss();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[text()='Show Agreement']")).click();
		Thread.sleep(2000);
		a.accept();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[text()='Add Remarks']")).click();
		Thread.sleep(2000);
		a.sendKeys("Remark done");
		Thread.sleep(2000);
		a.accept();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[text()='Proceed to Agreement']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[text()='Agree']")).click();
		Thread.sleep(2000);
		
	
		driver.close();

	}

}
