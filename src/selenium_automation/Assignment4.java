package selenium_automation;

public class Assignment4 {

	public static void main(String[] args) throws Exception {
		
		BaseClassAssignment4 obj1= new BaseClassAssignment4();
		
		//Button Exercise
		String url="https://web-locators-static-site-qa.vercel.app/Button";
		obj1.launchApplication(url);
		String buttonCssSelector="[class='buttonContent']"; // cssSelector 
		obj1.checkElementIsDisplay(buttonCssSelector); 
		obj1.checkElementIsEnable(buttonCssSelector);
		obj1.clickOnButtonElement(buttonCssSelector); 
		obj1.closeApplication();
		
		
		
		//textBox Exercise
		String url1="https://web-locators-static-site-qa.vercel.app/Edit";
		obj1.launchApplication(url1);
		String nameCssSelector="[placeholder$='name here']";
		obj1.checkElementIsDisplay(nameCssSelector);
		obj1.enterNameMethod(nameCssSelector, "Dinesh");
		String nationalityCssSelector="[placeholder$='nationality']";
		obj1.checkElementIsDisplay(nationalityCssSelector);
		obj1.nationalityMethod(nationalityCssSelector, "Indian");
		obj1.closeApplication();
		
		//image Exercise
		String url2="https://web-locators-static-site-qa.vercel.app/Image";
		obj1.launchApplication(url2);
		obj1.printImageAttributevalue("[class='Image_image1']","src","alt");
		obj1.closeApplication();
		
		//Checkbox Exercise
		String url3="https://web-locators-static-site-qa.vercel.app/Checkbox";
		obj1.launchApplication(url3);
		obj1.checkboxElementIsEnable("(//input[@type='checkbox'])[1]");
		obj1.clickOnCheckBox("(//input[@type='checkbox'])[4]");
		obj1.closeApplication();
		
		
		//radio button Exercise
		String url4="https://web-locators-static-site-qa.vercel.app/Radio";
		obj1.launchApplication(url4);
		obj1.radioButtonIsSelected("[value='female']");
		obj1.closeApplication();
	}

}
