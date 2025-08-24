package selenium_automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Wb_FacebookSingUp {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		driver.manage().window().maximize();
		Thread.sleep(1000);

		WebElement txtFirstName = driver.findElement(By.name("firstname"));
		WebElement txtLastName = driver.findElement(By.name("lastname"));
		WebElement txtMobile = driver.findElement(By.name("reg_email__"));
		WebElement txtPassword = driver.findElement(By.id("password_step_input"));
		WebElement drpDay = driver.findElement(By.id("day"));
		WebElement drpMonth = driver.findElement(By.id("month"));
		WebElement drpYear = driver.findElement(By.id("year"));
		WebElement rdMale = driver.findElement(By.xpath("//input[@value='2']"));

		if (txtFirstName.isDisplayed() == true && txtFirstName.isEnabled()) {
			txtFirstName.sendKeys("Dinesh");
			String firstType = txtFirstName.getAttribute("type");
			System.out.println(firstType);
			String firstValue = txtFirstName.getAttribute("value");
			System.out.println(firstValue);

		} else {
			System.out.println("Fail");
		}
		Thread.sleep(1000);
		if (txtLastName.isDisplayed() == true && txtLastName.isEnabled() == true) {
			txtLastName.sendKeys("patil");
			String firstType = txtLastName.getAttribute("type");
			System.out.println(firstType);
			String firstValue = txtLastName.getAttribute("value");
			System.out.println(firstValue);
		} else {
			System.out.println("fail");
		}

		if (drpDay.isDisplayed() == true && drpDay.isEnabled() == true) {
			drpDay.sendKeys("2");
		} else {
			System.out.println("Fail");
		}
		Thread.sleep(1000);
		if (drpMonth.isDisplayed() == true && drpMonth.isEnabled() == true) {
			drpMonth.sendKeys("jul");
		} else {
			System.out.println("Fail");
		}
		Thread.sleep(1000);
		if (drpYear.isDisplayed() == true && drpYear.isEnabled() == true) {
			drpYear.sendKeys("2024");
		} else {
			System.out.println("Fail");
		}
		Thread.sleep(1000);

		if (rdMale.isSelected() == false) {
			rdMale.click();
			String maleType = rdMale.getAttribute("type");
			System.out.println(maleType);
			String maleName = rdMale.getAttribute("name");
			System.out.println(maleName);
		} else {
			System.out.println("Fail");
		}

		Thread.sleep(1000);
		if (txtMobile.isDisplayed() == true && txtMobile.isEnabled() == true) {
			txtMobile.sendKeys("9033329315");
		} else {
			System.out.println("Fail");
		}
		Thread.sleep(1000);
		if (txtPassword.isDisplayed() == true && txtPassword.isEnabled() == true) {
			txtPassword.sendKeys("dinesh@123");
		} else {
			System.out.println("Fail");
		}
		driver.close();
	}

}
