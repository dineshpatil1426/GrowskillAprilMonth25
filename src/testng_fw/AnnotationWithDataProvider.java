package testng_fw;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AnnotationWithDataProvider {
	
	
	@DataProvider (name="Name-DataProvider")
	public Object[][] dataProvidar(){
		
		return new Object[][] {{"data one"},{"data-two"},{"data-three"}};
	}
	
	@Test(dataProvider = "Name-DataProvider")
	public void testdata(String data) {
		System.out.println("data is "+data);
	}

	
}
