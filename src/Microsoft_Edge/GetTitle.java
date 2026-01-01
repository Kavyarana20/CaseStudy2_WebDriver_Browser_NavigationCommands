package Microsoft_Edge;

import org.openqa.selenium.edge.EdgeDriver;

public class GetTitle {

	public static void main(String[] args) {
		System.setProperty("webdriver.edge.driver", "C:\\SeleniumCompletePrograms\\Launch_Edge_Browser\\Edge_Driver_jars\\msedgedriver.exe");
		EdgeDriver driver = new EdgeDriver();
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
