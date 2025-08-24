package selenium_automation;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidationCommands {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		Thread.sleep(1000);

		boolean frtNameDisplay = driver.findElement(By.name("firstname")).isDisplayed();
		if (frtNameDisplay) {
			System.out.println("Pass");
		} else {
			System.out.println("Fail");
		}
		boolean lNameEnable = driver.findElement(By.name("lastname")).isEnabled();
		if (lNameEnable) {
			System.out.println("Pass");
		} else {
			System.out.println("Fail");
		}
		// Select Female Radio button
		driver.findElement(By.xpath("//input[@value='1']")).click();
		Thread.sleep(1000);
		// Check Male Radio button
		boolean rdSelected = driver.findElement(By.xpath("//input[@value='2']")).isSelected();
		if (rdSelected) {
			System.out.println("Pass");
		} else {
			System.out.println("Fail");
		}

		String getCurrentPagetitle = driver.getTitle();
		System.out.println(getCurrentPagetitle);

		String currentPageUrl = driver.getCurrentUrl();
		System.out.println(currentPageUrl);

		String FirstdataType = driver.findElement(By.name("firstname")).getAttribute("data-type");
		System.out.println(FirstdataType);

		String lastdataType = driver.findElement(By.name("lastname")).getAttribute("data-type");
		System.out.println(lastdataType);

		String singUpTagName = driver.findElement(By.name("websubmit")).getTagName();
		System.out.println(singUpTagName);

		Dimension firstSize= driver.findElement(By.name("firstname")).getSize();
		System.out.println(firstSize);
		
		String ButtonName= driver.findElement(By.name("websubmit")).getText();
		System.out.println(ButtonName);
		

		driver.close();

	}

}
