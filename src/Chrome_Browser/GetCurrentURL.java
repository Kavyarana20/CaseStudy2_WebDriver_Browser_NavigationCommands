package Chrome_Browser;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetCurrentURL {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\SeleniumCompletePrograms\\CaseStudy2_WebDriver_Browser_NavigationCommands\\Chrome_Browser_jars\\chromedriver.exe");
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/");
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String OrgURL= "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		if(URL.equals(OrgURL))
		{
			System.out.println("Test case = Passed");
		}
		else {
			System.out.println("Test case = Failed");
		}

	}

}
