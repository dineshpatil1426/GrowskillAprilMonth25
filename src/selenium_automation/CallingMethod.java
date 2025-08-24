package selenium_automation;

public class CallingMethod {

	public static void main(String[] args) throws Exception {

			String url="https://www.facebook.com/";
			BaseClassMethod base= new BaseClassMethod();
			base.LunchApplication(url);
			base.checkElementIsEnable("//input[@id='email']");
			base.numberOfLinks("a");
			base.checktTitle();
			base.checkCurrentUrl(".com");
			base.checkTitleStart("k");
			base.closeApplication();

	}

}
