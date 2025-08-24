package selenium_automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbsoluteXpathPragram {
	
	

	public static void main(String[] args) throws Exception {

		  System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe"); 
		  WebDriver driver = new ChromeDriver();
		  driver.get("https://crio-qkart-frontend-qa.vercel.app/");
		  driver.manage().window().maximize(); 
		  Thread.sleep(2000);
		 

		// Print the label(text) of “LOGIN” button
		WebElement btnlogin = driver.findElement(By.xpath("/html/body/div/div/div/div[1]/div[3]/button[1]"));
		System.out.println("Login Text is :" + btnlogin.getText());
		Thread.sleep(1000);
		// Click on “LOGIN” button
		btnlogin.click();
		Thread.sleep(2000);
		
		WebElement txtUseName = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div[1]/div/input"));
		WebElement txtPassword = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div[2]/div/input"));
		WebElement btnLoginQkart = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/button"));
		// Enter text in Username textbox - “admin123” & Password textbox -“admin123”
		txtUseName.sendKeys("admin123");
		txtPassword.sendKeys("admin123");
		Thread.sleep(2000);
		
		// Click on “LOGIN TO QKART” button
		btnLoginQkart.click();

		Thread.sleep(5000);

		driver.close();

	}

}
