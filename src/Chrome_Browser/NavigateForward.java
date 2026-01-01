package Chrome_Browser;

import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateForward {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\SeleniumCompletePrograms\\CaseStudy2_WebDriver_Browser_NavigationCommands\\Chrome_Browser_jars\\chromedriver.exe");
		ChromeDriver driver= new ChromeDriver();
		driver.get("http://www.bing.com/");
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		 driver.navigate().to("https://www.freecrm.com/");
		 URL= driver.getCurrentUrl();
		 System.out.println(URL);
		 driver.navigate().forward();
		 
		 URL= driver.getCurrentUrl();
		 System.out.println(URL);

	}

}
