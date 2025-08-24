package selenium_automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpathProgram {

	public static void main(String[] args) throws Exception   {

		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://crio-qkart-frontend-qa.vercel.app/");
		driver.manage().window().maximize();
		Thread.sleep(2000);

		// Print the label(text) of “LOGIN” button
		WebElement btnlogin = driver.findElement(By.xpath("//button[text()='Login']"));
		System.out.println("Login Text is :" + btnlogin.getText());
		Thread.sleep(1000);
		// Click on “LOGIN” button
		btnlogin.click();
		Thread.sleep(2000);
		
		WebElement txtUseName = driver.findElement(By.xpath("//input[@name='username']"));
		WebElement txtPassword = driver.findElement(By.xpath("//input[@name='password']"));
		WebElement btnLoginQkart = driver.findElement(By.xpath("//button[text()='Login to QKart']"));
		// Enter text in Username textbox - “admin123” & Password textbox -“admin123”
		txtUseName.sendKeys("admin123");
		txtPassword.sendKeys("admin123");
		Thread.sleep(2000);
		
		// Click on “LOGIN TO QKART” button
		btnLoginQkart.click();
		Thread.sleep(3000);
		
		driver.close();

	}

}
