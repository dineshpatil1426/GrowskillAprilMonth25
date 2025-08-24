package selenium_automation;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment3 {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		// 1.Launch the chrome browser.
		WebDriver driver = new ChromeDriver();
		// 2.Open URL:
		driver.get("https://web-locators-static-site-qa.vercel.app/Dropdown");
		driver.manage().window().maximize();
		Thread.sleep(2000);

		// 3.Locate the dropdown “Which country do you want to travel”
		WebElement drpCountry = driver.findElement(By.className("dropdown"));
		
		// 3.1.Select “Australia” using selectByVisibleText() method
		Select selectCountry = new Select(drpCountry);
		selectCountry.selectByVisibleText("Australia");
		
		// 3.2.Check if this dropdown allows multiple selection
		Boolean isMultipleOption = selectCountry.isMultiple();
		System.out.println("Country Dropdown of  mutiple selection is: " + isMultipleOption);

		Thread.sleep(2000);

		// 4.Locate and move to the “MULTI SELECT DROPDOWN” tab
		WebElement multiSelectTab = driver.findElement(By.xpath("//button[span//text()='Multi Select Dropdown']"));
		multiSelectTab.click();
		Thread.sleep(2000);

		// 5.Locate the dropdown “Skills”
		WebElement drpSkills = driver.findElement(By.className("multi"));

		Select selectSkills = new Select(drpSkills);
		boolean isDrpMultiSkills = selectSkills.isMultiple();
		// 5.1 Check if this dropdown allows multiple selection
		if (isDrpMultiSkills) {
			System.out.println("Skills dropdown Of multiple selection is : " + isDrpMultiSkills);

			// 5.2 Few of the options are selected by default. Retrieve and print these
			List<WebElement> selectedOption = selectSkills.getAllSelectedOptions();
			System.out.print("Selected Option is : ");
			for (WebElement op : selectedOption) {
				System.out.print(op.getText());
				System.out.print(",");
			}

		} else {
			System.out.println("fail");
		}
		Thread.sleep(2000);
		driver.close();

	}

}
