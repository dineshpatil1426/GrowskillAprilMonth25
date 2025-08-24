package selenium_automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClassAssignment4 {

	public WebDriver driver;

	public void launchApplication(String appUrl) throws Exception {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get(appUrl);
		driver.manage().window().maximize();
		Thread.sleep(2000);
	}

	public void closeApplication() throws Exception {
		Thread.sleep(2000);
		driver.close();
	}

	public void checkElementIsDisplay(String loc) {

		boolean elementIsDidplay = driver.findElement(By.cssSelector(loc)).isDisplayed();
		if (elementIsDidplay == true) {
			System.out.println("Pass");
		} else {
			System.out.println("Fail");
		}
	}

	public void checkElementIsEnable(String loc) {

		boolean elementIsEnable = driver.findElement(By.cssSelector(loc)).isEnabled();
		if (elementIsEnable == true) {
			System.out.println("Pass");
		} else {
			System.out.println("Fail");
		}
	}

	// Click on Button Method
	public void clickOnButtonElement(String loc) throws Exception {

		Thread.sleep(1000);
		driver.findElement(By.cssSelector(loc)).click();
	}

	// Enter Name Method
	public void enterNameMethod(String loc, String yourName) throws Exception {
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(loc)).sendKeys(yourName);
	}

	// Your Nationality Method
	public void nationalityMethod(String loc, String yourNationality) throws Exception {
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(loc)).sendKeys(yourNationality);
	}

	public void printImageAttributevalue(String loc, String src, String alt) throws Exception {

		Thread.sleep(2000);
		WebElement eyseImage = driver.findElement(By.cssSelector(loc));
		String getSrcText = eyseImage.getAttribute(src);
		String getAltText = eyseImage.getAttribute(alt);
		System.out.println("print the below src Value: " + getSrcText);
		System.out.println("print the below alt Value: " + getAltText);

	}

	// Verify checkbox QA is enabled
	public void checkboxElementIsEnable(String loc) {
		boolean elementIsEnable = driver.findElement(By.xpath(loc)).isEnabled();
		if (elementIsEnable == true) {
			System.out.println("Pass");
		} else {
			System.out.println("Fail");
		}
	}

	// select "DSA" Checkbox
	public void clickOnCheckBox(String loc) throws Exception {
		Thread.sleep(2000);
		driver.findElement(By.xpath(loc)).click();
	}

	public void radioButtonIsSelected(String loc) throws Exception {
		Thread.sleep(2000);
		WebElement femaleRadio = driver.findElement(By.cssSelector(loc));
		boolean femaleRadioIsSelected = femaleRadio.isSelected();
		if (femaleRadioIsSelected) {
			System.out.println("Pass");
		} else {
			System.out.println("Fail");
			Thread.sleep(1000);
			femaleRadio.click();
		}

	}

}
