package testng_fw;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationBasic {
	
	@Test
	public void testcase1() {
		System.out.println("Test Case scenario 1");
	}
	
	 @Test
	public void testcase2() {
		System.out.println("Test Case scenario 2");
	}
	@Test
	public void testcase3() {
		System.out.println("Test Case scenario 3");
	}
	@BeforeMethod
	public void aeforeMethod() {
		System.out.println("This is Before Method ");
	}
	@AfterMethod
	public void afterMethod() {
		System.out.println("This is after Method ");
	}
	@BeforeClass
	public void beforeClass() {
		System.out.println("This is before Class");
	}
	@AfterClass
	public void AfterClass() {
		System.out.println("This is After Class");
	}
	
	@BeforeTest
	public void beforeTest() {
		System.out.println("This is before Test");
	}
	@AfterTest
	public void afterTest() {
		System.out.println("This is after Test");
	}
	
	@BeforeSuite
	public void beforeSuite() {
		System.out.println("This is before Suite");
	}
	
	@AfterSuite
	public void afterSuite() {
		System.out.println("This is after Suite");
	}
	
	
}
