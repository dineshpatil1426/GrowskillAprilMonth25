package selenium_automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/buttons");
		driver.manage().window().maximize();
		Thread.sleep(2000);

		WebElement doubleClick = driver.findElement(By.id("doubleClickBtn"));
		Actions a = new Actions(driver);
		a.doubleClick(doubleClick).perform();
		WebElement doubleText = driver.findElement(By.xpath("//a[@id='close-fixedban']"));
		String doubleCompareText = "You have done a double click";
		System.out.println(doubleText.getText());
		if (doubleText.getText().equals(doubleCompareText)) {
			System.out.println("pass");
		} else {
			System.out.println("Fail");
		}
		Thread.sleep(2000);
		WebElement btnRightClick = driver.findElement(By.id("rightClickBtn"));
		a.contextClick(btnRightClick).perform();

		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Click Me']")).click();

		Thread.sleep(2000);
		driver.close();

	}

}
