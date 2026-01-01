package Microsoft_Edge;

import org.openqa.selenium.edge.EdgeDriver;

public class NavigateRefresh {

	public static void main(String[] args) {
		System.setProperty("webdriver.edge.driver", "C:\\SeleniumCompletePrograms\\Launch_Edge_Browser\\Edge_Driver_jars\\msedgedriver.exe");
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://www.freecrm.com/");
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		driver.navigate().refresh();

	}

}
