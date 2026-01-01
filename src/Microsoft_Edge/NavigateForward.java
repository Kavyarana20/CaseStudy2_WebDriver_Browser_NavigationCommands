package Microsoft_Edge;

import org.openqa.selenium.edge.EdgeDriver;

public class NavigateForward {

	public static void main(String[] args) {
		System.setProperty("webdriver.edge.driver", "C:\\SeleniumCompletePrograms\\Launch_Edge_Browser\\Edge_Driver_jars\\msedgedriver.exe");
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://demo.opencart.com/");
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		 driver.navigate().to("http://www.bing.com/");
		 URL= driver.getCurrentUrl();
		 System.out.println(URL);
		 driver.navigate().forward();
		 
		 URL= driver.getCurrentUrl();
		 System.out.println(URL);

	}

}
