package selenium_automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalNumberOfLinks {

	public static void main(String[] args) throws Exception {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.rediff.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		List<WebElement> totalNumOfLink=driver.findElements(By.tagName("a"));
		List<WebElement> totalNumOfImages=driver.findElements(By.tagName("img"));
		
		
		System.out.println("Total Number of links are : "+totalNumOfLink.size());
		System.out.println("Total Number of image are : "+totalNumOfImages.size());
		
		for(WebElement wb:totalNumOfLink) {
			String linkName=wb.getText();
			String linkURL=wb.getAttribute("href");
			//System.out.println(linkName+"-"+linkURL);
			if(linkName.startsWith("M")) {
				System.out.println(linkName);
			}
		}
		
		if(totalNumOfLink.size()>totalNumOfImages.size()) {
			System.out.println("Links is Greater than of images");
		}else {
			System.out.println("images is Greater than of Links");
		}
		
		driver.close();

	}

}
