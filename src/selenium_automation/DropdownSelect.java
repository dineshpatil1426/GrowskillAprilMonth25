package selenium_automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownSelect {

	public static void main(String[] args) throws Exception {
		

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		
		WebElement day = driver.findElement(By.id("day"));
		WebElement month=driver.findElement(By.id("month"));
		WebElement year= driver.findElement(By.id("year"));
		
		Select obj1= new Select(day);
		obj1.selectByValue("31");
		//obj1.selectByIndex(30);
		//obj1.selectByVisibleText("31");
		Select obj2= new Select(month);
		//obj2.selectByValue("3");
		obj2.selectByIndex(2);
		//obj2.selectByVisibleText("Mar");
		Select obj3= new Select(year);
		//obj3.selectByValue("2017");
		//obj3.selectByIndex(111);
		obj3.selectByVisibleText("2017");
		
		
	 boolean multiDropdown=	obj1.isMultiple(); 
	 System.out.println(multiDropdown);
	 
	    List<WebElement> option= obj2.getOptions();
			System.out.println(option.size());
		for(WebElement op:option) {
			System.out.println(op.getText());
		}
		
	   WebElement firstselection=obj2.getFirstSelectedOption();
	   
	   System.out.println(firstselection.getText());
		
		
		driver.close();
		

	}

}
