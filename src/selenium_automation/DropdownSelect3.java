package selenium_automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownSelect3 {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://web-locators-static-site-qa.vercel.app/Dropdown");
		driver.manage().window().maximize();
		Thread.sleep(2000);

		WebElement drpCountry = driver.findElement(By.className("dropdown"));
		WebElement drpMoviesList = driver.findElement(By.className("dropdown"));
		WebElement drpFruitList = driver.findElement(By.className("dropdown"));

		Select obj1 = new Select(drpCountry);
		obj1.selectByVisibleText("Australia");
		Thread.sleep(2000);

		Select obj2 = new Select(drpMoviesList);
		List<WebElement> listoption = obj2.getOptions();
		for (WebElement list : listoption) {
			String lisName = list.getText();
			if (lisName.equals("Carlos Abbott")) {
				obj2.selectByVisibleText("Carlos Abbott");
			}
		}
		Thread.sleep(2000);

		Select obj3 = new Select(drpFruitList);
		obj3.selectByVisibleText("oranges");
		Thread.sleep(2000);

		driver.close();

	}

}
