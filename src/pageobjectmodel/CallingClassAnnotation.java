package pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;

public class CallingClassAnnotation {

	public static void main(String[] args) throws Exception {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		PageobjectAnnotation p= PageFactory.initElements(driver, PageobjectAnnotation.class);
		
		p.uid.isDisplayed();
		p.uid.isEnabled();
		p.uid.sendKeys("dinesh@gmail.com");
		Thread.sleep(1000);
		p.pwd.isDisplayed();
		p.pwd.sendKeys("dinesh@123");
		Thread.sleep(1000);
		p.btnlogin.isDisplayed();
		p.forgotlink.isDisplayed();
		
		Thread.sleep(2000);
		driver.close();

	}

}
