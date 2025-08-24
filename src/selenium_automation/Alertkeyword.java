package selenium_automation;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertkeyword {

	public static void main(String[] args) throws Exception {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		 WebElement btnbutton= driver.findElement(By.xpath("//button[@name='proceed']"));
		 btnbutton.click();
		
		Alert a=driver.switchTo().alert();
		Thread.sleep(2000);
		System.out.println(a.getText());
		
		a.dismiss();
		
		driver.findElement(By.xpath("//input[@name='login']")).sendKeys("Dinesh");
		Thread.sleep(2000);
		btnbutton.click();
		Thread.sleep(2000);
		a.dismiss();
		
		Thread.sleep(2000);
		driver.close();

	}

}
