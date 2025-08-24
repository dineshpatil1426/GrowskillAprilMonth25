package selenium_automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindsElementsTask {

	public static void main(String[] args) throws Exception {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		List<WebElement> linkNameCount=driver.findElements(By.tagName("a"));
		List<WebElement> buttonCount=driver.findElements(By.tagName("button"));
		
		
		System.out.println("Number of Count of the links are :"+linkNameCount.size());
		System.out.println("Number of Count of the button are :"+buttonCount.size());
		
		
		for(WebElement wb:linkNameCount) {
			String linkName=wb.getText();
			System.out.println(linkName);
		}
		
		if(linkNameCount.size()>buttonCount.size()) {
			System.out.println("Link count is Greater than Button count");
		}else {
			System.out.println("Button count is Greater than Link count");
		}
		if(linkNameCount.size() >=0) {
			WebElement lastlink= linkNameCount.get(2);
			System.out.println("Click on Last link: "+lastlink.getText() +"==>"+lastlink.getAttribute("href"));
			lastlink.click();
		}
		
		Thread.sleep(2000);
		driver.close();
	}

}
