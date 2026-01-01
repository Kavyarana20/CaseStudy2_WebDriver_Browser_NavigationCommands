package Chrome_Browser;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetTitleDemo {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\SeleniumCompletePrograms\\CaseStudy2_WebDriver_Browser_NavigationCommands\\Chrome_Browser_jars\\chromedriver.exe");
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/");
		String OrgTitle ="OrangeHRM";
		String Title = driver.getTitle();
		System.out.println(Title);
		if(Title.equals(OrgTitle))
		{
			System.out.println("Test case = Passed");
		}
		else {
			System.out.println("Test case = Failed");
		}
		
		
		

	}

}
