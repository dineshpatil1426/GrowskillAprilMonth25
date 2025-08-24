package selenium_automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookPracticalTestCase {

	public static void main(String[] args) throws Exception {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		Thread.sleep(1000);
		String appTitle= driver.getTitle();
		String appUrl=driver.getCurrentUrl();
		
		// 1. Application title Length should be Greater than application Url  Length
		if(appTitle.length()>appUrl.length()) {
			System.out.println("Application title Length is Greater than application Url Length");
		}else {
			System.out.println("Application title  Length is Less than application Url Length");
		}
		
		//2. Click on Login button 
		// Login button should be available and should be enable
		
		driver.findElement(By.name("login")).click();
		
		boolean btnDisplay= driver.findElement(By.id("loginbutton")).isDisplayed();
		boolean btnEnable= driver.findElement(By.id("loginbutton")).isEnabled();
		
		if(btnDisplay) {
			System.out.println("Login button is display");
		}else {
			System.out.println("Login button is not display");
		}
		
		if(btnEnable) {
			System.out.println("Login button is Enable");
		}else {
			System.out.println("Login button is not Enable");
		}
		
		//3. Click on forgot Password Link 
		//title of the page should not contains "password1"
		
		driver.findElement(By.xpath("//a[text()='Forgotten password?']")).click();
		//driver.findElement(By.className("_97w4")).click();
		
		String forgotTitle=	driver.getTitle();
		
		if(!forgotTitle.contains("password1")) {
			
			System.out.println("Forgot title page should not contains \"password1\"");
		}else {
			System.out.println("Forgot title page contains is same as \"password1\"");
		}
		
		//4.verify  the Search button
		// Search button should be available and should be enable
		
		boolean srbtnDisplay= driver.findElement(By.id("did_submit")).isDisplayed();
		boolean srbtnEnabled=driver.findElement(By.id("did_submit")).isEnabled();
		
		if(srbtnDisplay) {
			System.out.println("Search button is display"); 
		}else {
			System.out.println("Search button is not display"); 
		}
		
		if(srbtnEnabled) {
			System.out.println("Search button is Enable");
		}else {
			System.out.println("Search button is not Enable");
		}
		
		driver.close();
	}

}
