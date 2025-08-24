package selenium_automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableAssignment5 {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://web-locators-static-site-qa.vercel.app/Web%20Table");
		driver.manage().window().maximize();
		Thread.sleep(2000);

		// Print total Number of Columns in the table

		WebElement shoesTable = driver.findElement(By.xpath("//table[@class='MuiTable-root css-1owb465']"));
		List<WebElement> shoesTh = shoesTable.findElements(By.tagName("th"));
		System.out.println("Number of Columns is :" + shoesTh.size());
		Thread.sleep(2000);

		// Select “Static Table - Subject Topper” table
		driver.findElement(By.xpath("(//button[@type='button'])[2]")).click();
		Thread.sleep(1000);

		// List/Print the names of all header columns
		WebElement subjectTable = driver.findElement(By.xpath("(//table[@class='MuiTable-root css-1owb465'])"));
		List<WebElement> subjectTh = subjectTable.findElements(By.tagName("th"));

		System.out.println("------------SubjectTable names of all header columns---------------");
		for (WebElement th : subjectTh) {
			System.out.println(th.getText());
		}
		Thread.sleep(1000);
		System.out.println("------------Print all the subject name from column 2---------------");
		List<WebElement> subjectdata = subjectTable.findElements(By.xpath("//table[@class='MuiTable-root css-1owb465']//td[2]"));
		for(WebElement data:subjectdata) {
			System.out.println(data.getText());
		}

		Thread.sleep(2000);
		driver.close();

	}

}
