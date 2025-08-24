package datadriven_fm;

import java.io.FileInputStream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import jxl.Sheet;
import jxl.Workbook;

public class FaceBookLogin {

	public static void main(String[] args) throws Exception {
		
		FileInputStream f= new FileInputStream("C:\\Users\\patil\\OneDrive\\Desktop\\Growskillexel.xls");
		Workbook wk= Workbook.getWorkbook(f);
		Sheet s= wk.getSheet("FacebookLogin");
		
		System.setProperty("webdriver.chrome.driver",s.getCell(1, 14).getContents());
		WebDriver driver= new ChromeDriver();
		driver.get(s.getCell(1,2).getContents());
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		Thread.sleep(2000);
		driver.findElement(By.xpath(s.getCell(1,5).getContents())).sendKeys(s.getCell(1,10).getContents());
		Thread.sleep(2000);
		driver.findElement(By.xpath(s.getCell(1,6).getContents())).sendKeys(s.getCell(1,11).getContents());
		Thread.sleep(2000);
		driver.findElement(By.xpath(s.getCell(1,7).getContents())).click();
		Thread.sleep(2000);
		driver.close();

	}

}
