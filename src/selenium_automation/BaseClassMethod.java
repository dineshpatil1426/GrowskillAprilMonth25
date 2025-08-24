package selenium_automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClassMethod {

	public static WebDriver driver;
	
	public void LunchApplication(String appUrl) throws Exception {

		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get(appUrl);
		driver.manage().window().maximize();
		Thread.sleep(2000);
	}

	public void closeApplication() {
		driver.close();
	}

	public void checkElementIsEnable(String loc) {

		boolean elementIsEnable = driver.findElement(By.xpath(loc)).isEnabled();
		if (elementIsEnable == true) {
			System.out.println("Pass");
		} else {
			System.out.println("Fail");
		}
	}

	public void numberOfLinks(String loc) {

		List<WebElement> linkcount = driver.findElements(By.tagName(loc));

		if (linkcount.size() == 20) {
			System.out.println("pass");
		} else {
			System.out.println("Fail");
		}
	}

	public void checktTitle() {
		String titleLength = driver.getTitle();
		if (titleLength.length() == 30) {
			System.out.println("pass");
		} else {
			System.out.println("Fail");
		}
	}

	public void checkCurrentUrl(String comp) {
		String currenturl = driver.getCurrentUrl();

		if (currenturl.contains(comp)) {
			System.out.println("pass");
		} else {
			System.out.println("Fail");
		}
	}

	public void checkTitleStart(String s) {
		String Title = driver.getTitle();
		if (Title.startsWith(s)) {
			System.out.println("pass");
		} else {
			System.out.println("Fail");
		}
	}
	
}
