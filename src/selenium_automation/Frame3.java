package selenium_automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frame3 {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://web-locators-static-site-qa.vercel.app/Frames");
		driver.manage().window().maximize();
		Thread.sleep(2000);

		WebElement iFrame = driver.findElement(By.xpath("(//iframe[@class='iframe'])[1]"));

		WebElement btnAccept = driver.switchTo().frame(iFrame).findElement(By.xpath("//button[@class='button_frames']"));
		
		if(btnAccept.isDisplayed() && btnAccept.isEnabled()) {
			System.out.println("pass");
			btnAccept.click();
		}else {
			System.out.println("Fail");
			
		}

		driver.close();

	}

}
