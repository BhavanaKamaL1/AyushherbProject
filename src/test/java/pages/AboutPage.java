package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AboutPage {

	WebDriver driver;

	@FindBy(xpath="/html/body/div[2]/div/header/div/div/section[2]/div/div/div/div/div/nav[1]/ul/li[4]/a/span")
	WebElement aboutpath;
	
	@FindBy(xpath="/html/body/div[2]/div/footer/div/div/div/section/div/div/div/section/div/div[3]/div/div/div/div/form/p[1]/label/span/input")
	WebElement emailfield;
	
	@FindBy(xpath="/html/body/div[2]/div/footer/div/div/div/section/div/div/div/section/div/div[3]/div/div/div/div/form/p[2]/input")
	WebElement submit;
	
	public AboutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void checkabout() {
		aboutpath.click();
		
	}
	
	//using data driven testing
	public void emailpass() {
		
		emailfield.click();
		emailfield.clear();
		emailfield.sendKeys("smith@gmail.com");
	}
	
//	public void emailpasses(String email) {
//		
//		emailfield.click();
//		emailfield.clear();
//		emailfield.sendKeys(email);
//	}
	
	public void clicksubmit() {
		submit.click();
	}
	
	
	public void enlargedetails() {
		WebElement a = driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/main[1]/div[1]/section[5]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/span[1]/i[2]"));
		WebElement b = driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/main[1]/div[1]/section[5]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/span[1]/i[1]"));
		if(a.isSelected()) {
			a.click();		
		}else {
			System.out.println("a is enabled");
		}
		if(b.isSelected()) {
			b.click();
		}else {
			System.out.println("b already enabled");
		}
		
		
	}
	
}
