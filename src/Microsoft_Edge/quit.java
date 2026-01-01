package Microsoft_Edge;

import org.openqa.selenium.edge.EdgeDriver;

public class quit {

	public static void main(String[] args) {
		System.setProperty("webdriver.edge.driver", "C:\\SeleniumCompletePrograms\\CaseStudy2_WebDriver_Browser_NavigationCommands\\MsEdge_Browser_jars\\msedgedriver.exe");
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://www.hollandandbarrett.com/?msockid=319f75fdc09b6076372a6345c13961d6");
   
		driver.quit();
	}

}
