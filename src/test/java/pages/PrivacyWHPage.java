package pages;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

import junit.framework.Assert;

public class PrivacyWHPage {

	WebDriver driver;
	
	By Ayprivacy=By.xpath("/html/body/div[2]/div/footer/div/div/div/div[6]/div/div[3]/div/div/div/nav/ul/li[2]/a/span");
	
	public PrivacyWHPage(WebDriver driver) {
		this.driver=driver;
	}

	public void redirectToPrivacy() throws IOException {
		
		WebElement privacy = driver.findElement(Ayprivacy);
		//Scroll to bottom of the page
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000)", "");
		
		//screenshort privacy policy
		File ss=privacy.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(ss, new File("./Screenshot/privacy.png"));
		
		privacy.click();
		
	}
	
	
	public void youtubewindowhandle() throws IOException {
		String parentwindow = driver.getWindowHandle();
		
		String actual = driver.getTitle();
		System.out.println("Parent window title: "+actual);
		String expected="Privacy Policy – How We Protect Your Data | Ayush Herbs";
		Assert.assertEquals(actual, expected);
		
		driver.findElement(By.xpath("/html/body/div[2]/div/footer/div/div/div/div[6]/div/div[1]/div/div/div/div/span[4]/a/i")).click();
		
		Set<String> childwindow = driver.getWindowHandles();
		
		for(String youtubehandle:childwindow) {
			System.out.println(youtubehandle);
			
			if(!youtubehandle.equalsIgnoreCase(parentwindow)) {
				driver.switchTo().window(youtubehandle);
				
				//take full image of youtube window
				File image =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
				FileHandler.copy(image, new File("./Screenshot/fullimage.png"));
				driver.close();
			}
			else {
				driver.switchTo().window(parentwindow);
			}
		}
	}
	
	
}
