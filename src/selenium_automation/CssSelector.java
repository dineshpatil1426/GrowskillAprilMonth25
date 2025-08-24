package selenium_automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {

	public static void main(String[] args) throws Exception {
		
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://web-locators-static-site-qa.vercel.app/Image");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement eyseicon=driver.findElement(By.cssSelector("[class='Image_image1']"));
		System.out.println(eyseicon.getAttribute("src"));
		System.out.println(eyseicon.getAttribute("alt"));
		
		
		driver.close();

	}

}
