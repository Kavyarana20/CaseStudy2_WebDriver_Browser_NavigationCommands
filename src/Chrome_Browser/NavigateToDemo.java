package Chrome_Browser;

import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateToDemo {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\SeleniumCompletePrograms\\CaseStudy2_WebDriver_Browser_NavigationCommands\\Chrome_Browser_jars\\chromedriver.exe");
		ChromeDriver driver= new ChromeDriver();
		driver.navigate().to("https://demo.opencart.com/");
		String URL = driver.getCurrentUrl();
		System.out.println(URL);

	}

}
