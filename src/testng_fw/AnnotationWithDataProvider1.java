package testng_fw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AnnotationWithDataProvider1 {
	
	WebDriver driver;
	@BeforeMethod
	public void lunchApp() {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\patil\\OneDrive\\Desktop\\Selenium jar\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}

	@AfterMethod
	public void closeApp() {
		driver.close();
	}
	
	@DataProvider(name="Name-DataProvider")
	public Object[][] dataProvider(){
		
		Object[][] obj=new Object[3][2];
		obj[0][0]="Dinesh";  obj[0][1]="Dinesh@123";
		obj[1][0]="Poonam";  obj[1][1]="Poonam@123";
		obj[2][0]="Aarav";  obj[2][1]="Aarav@123";
		
		return obj;
	}
	
	@Test(dataProvider = "Name-DataProvider")
	public void login(String uid,String pass ) throws Exception {
		
		driver.findElement(By.id("email")).sendKeys(uid);
		Thread.sleep(2000);
		driver.findElement(By.id("pass")).sendKeys(pass);
		Thread.sleep(2000);
		String title=	driver.getTitle();
		System.out.println(title);
	}

}
