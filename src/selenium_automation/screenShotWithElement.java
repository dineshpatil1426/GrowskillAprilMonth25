package selenium_automation;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class screenShotWithElement {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);

		WebElement fLogo = driver.findElement(By.xpath("//img[@alt='Facebook']"));
		File f=fLogo.getScreenshotAs(OutputType.FILE);
		Files.copy(f, new File("C:\\Users\\patil\\OneDrive\\Desktop\\Screenshot\\facebooklogo.png"));

		driver.close();

	}

}
