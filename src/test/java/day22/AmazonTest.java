package day22;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class AmazonTest {

	/*Test case
	1. Launch Browser (Chrome/Firefox)
	2. Open URL  https://www.amazon.in/
	3. Validate title should be "Your store"	
	4. Close browser
	*/

		@Test
		public void amazonTestBrowser() {
				
//				System.out.println("testing....");

				// Launch Browser
				WebDriver driver = null;
				String browser = "chrome";
				
				if(browser.equalsIgnoreCase("chrome")) {
					driver = new ChromeDriver();
				} else if(browser.equalsIgnoreCase("firefox")) {
					driver = new FirefoxDriver();
					
				}

				driver.get("https://www.amazon.in/");
				driver.manage().window().maximize();
				String act_title = driver.getTitle();	
				System.out.println("Actual title is:"+act_title);

				//Open URL https://www.amazon.in/

				//Validate title should be "Your store"	
				
				if(act_title.equalsIgnoreCase("Amazon.in: Online Shopping India - Buy mobiles, laptops, cameras, books, watches, apparel, shoes and e-Gift Cards. Free Shipping & Cash on Delivery Available.")) 
				{
					System.out.println("Test Passed");
				} else 
				{
					System.out.println("Test Failed");
				}
				asserTrue(act_title.contains("Amazon.in: Online Shopping India - Buy mobiles, laptops, cameras, books, watches, apparel, shoes and e-Gift Cards. Free Shipping & Cash on Delivery Available."));
				
				//Close browser
				driver.close();
			}

		private void asserTrue(boolean contains) {
			// TODO Auto-generated method stub
			
		}
		}

