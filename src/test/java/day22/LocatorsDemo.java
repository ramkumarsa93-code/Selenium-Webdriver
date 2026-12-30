package day22;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LocatorsDemo {

	@Test
	public void loginDemo() {
		
	WebDriver driver = new ChromeDriver();
	
	driver.get("https://www.opencart.com/");
	driver.manage().window().maximize();
	
//	name
//	driver.findElement(By.name("search")).sendKeys("Mac");
	
//	id	
//	boolean logoDisplayStatus = driver.findElement(By.id("OpenCart - Open Source Shopping Cart Solution")).isDisplayed();
//	System.out.println(logoDisplayStatus);
	
//	linktext & partial linktext
//	driver.findElement(By.linkText("Tablets")).click();
//	driver.findElement(By.partialLinkText("Table")).click();
	
//  classname
//	List<WebElement> headerlinks = driver.findElements(By.className("list-inline-item"));
//	System.out.println("total no of header links"+ headerlinks.size());
	
//	tagname
//	List<WebElement> links =  driver.findElements(By.tagName("a"));
//	System.out.println("total no of links"+ links.size());
	
	List<WebElement> images =  driver.findElements(By.tagName("img"));
	System.out.println("total no of images"+ images.size());
	driver.close();
	
	
	
	}
}
