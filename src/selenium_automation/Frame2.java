package selenium_automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frame2 {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://docs.oracle.com/javase/7/docs/api/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement f1 = driver.findElement(By.xpath("//frame[@name='packageListFrame']"));
		
		
		List<WebElement> listCount = driver.switchTo().frame(f1).findElements(By.tagName("a"));
		System.out.println(listCount.size());
		
		for(WebElement ref: listCount) {
		  String lName=	ref.getText();
		  if(lName.contains("lang")) {
			System.out.println(ref.getText());
			}
		}
		
		driver.switchTo().parentFrame();
		WebElement f2 = driver.findElement(By.xpath("//frame[@name='packageFrame']"));
		List<WebElement> listCount1 = driver.switchTo().frame(f2).findElements(By.tagName("a"));
		System.out.println(listCount1.size());
		
		driver.switchTo().parentFrame();
		WebElement f3 = driver.findElement(By.xpath("//frame[@name='classFrame']"));
		List<WebElement> listCount3 = driver.switchTo().frame(f3).findElements(By.tagName("a"));
		System.out.println(listCount3.size());
		
		
		
		driver.close();

	}

}
