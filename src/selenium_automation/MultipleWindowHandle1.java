package selenium_automation;

import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindowHandle1 {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//*[text()='Meta Pay']")).click();
		driver.findElement(By.xpath("//*[text()='Meta Store']")).click();

		Set<String> wd = driver.getWindowHandles();
		System.out.println(wd.size());

		for (String ref : wd) {
			driver.switchTo().window(ref);
			String title = driver.getTitle();
			Thread.sleep(2000);
			
			if (title.contains("book")) {
				System.out.println(title);
				driver.close();
			}
		}

		driver.quit();

	}

}
