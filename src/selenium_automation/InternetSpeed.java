package selenium_automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class InternetSpeed {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://fast.com/");
		driver.manage().window().maximize();
		Thread.sleep(17000);

		String speedTest = driver.findElement(By.id("speed-value")).getText();
		String speedunit = driver.findElement(By.id("speed-units")).getText();

		System.out.println(" Your internet speed is : " + speedTest + " " + speedunit);

		driver.close();

	}

}
