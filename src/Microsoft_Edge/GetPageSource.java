package Microsoft_Edge;

import org.openqa.selenium.edge.EdgeDriver;

public class GetPageSource {

	public static void main(String[] args) {
		System.setProperty("webdriver.edge.driver", "C:\\SeleniumCompletePrograms\\Launch_Edge_Browser\\Edge_Driver_jars\\msedgedriver.exe");
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/");
		String pageSource= driver.getPageSource();
		System.out.println(pageSource);

	}

}
