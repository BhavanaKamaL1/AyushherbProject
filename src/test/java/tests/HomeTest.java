package tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.HomePage;

public class HomeTest extends BaseClass {
	

		
	@Test(priority=1)
	public void testhome() throws IOException {
		HomePage hometest = new HomePage(driver);
		hometest.imageverification();
		hometest.scrollandscreenshot();
		
		
	}
	
	@Test(priority=2)
	public void hovering() {
		HomePage hometest = new HomePage(driver);
		hometest.hover();
	
	}
	
	@Test(priority=3)
	public void menutest() {
		HomePage hometest = new HomePage(driver);
		hometest.menubaritems();
		hometest.checkCategorylinks();
		hometest.checkQuickLinks();
	
	}
	
	@Test
	public void coderesponsetest() throws IOException {                      //response code
		
		HomePage hometest = new HomePage(driver);
		
		List<WebElement> link = driver.findElements(By.tagName("a"));
		System.out.println("total links: "+link.size());
		for(WebElement li:link) {
			
			String homelinks=li.getAttribute("href");
			hometest.responseVerify(homelinks);
			
		}
	}
	
	
}
