package day21;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

/*Test case
1. Launch Browser (Chrome)
2. Open URL https://www.opencart.com/
3. Validate title should be "Your store"	
4. Close browser
*/


public class FirstTestCaseInEdgeBrowser {

	@Test
	public void firstTestBrowser() {
			
//			System.out.println("testing....");

			// Launch Browser
			ChromeDriver driver = new ChromeDriver();
//			WebDriver driver = new EdgeDriver();
//			WebDriver driver = new FirefoxDriver();
		
			//Open URL https://www.opencart.com/
			driver.get("https://www.opencart.com/");

			//Validate title should be "Your store"	
			String act_title = driver.getTitle();	
			
			if(act_title.equalsIgnoreCase("OpenCart - Open Source Shopping Cart Solution")) 
			{
				System.out.println("Test Passed");
			} else 
			{
				System.out.println("Test Failed");
			}
			
			//Close browser
			driver.close();
		}
	}

