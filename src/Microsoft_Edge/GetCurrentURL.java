package Microsoft_Edge;

import org.openqa.selenium.edge.EdgeDriver;

public class GetCurrentURL {

	public static void main(String[] args) {
		System.setProperty("webdriver.edge.driver", "C:\\SeleniumCompletePrograms\\Launch_Edge_Browser\\Edge_Driver_jars\\msedgedriver.exe");
		EdgeDriver driver = new EdgeDriver();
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
