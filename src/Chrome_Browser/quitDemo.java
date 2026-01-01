package Chrome_Browser;

import org.openqa.selenium.chrome.ChromeDriver;

public class quitDemo {
	public static void main(String[] args) {
		System.setProperty("webdriver.edge.driver", "C:\\\\SeleniumCompletePrograms\\\\CaseStudy2_WebDriver_Browser_NavigationCommands\\\\Chrome_Browser_jars\\\\chromedriver.exe");
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.hollandandbarrett.com/?msockid=319f75fdc09b6076372a6345c13961d6");
   
		driver.quit();
	}

}
