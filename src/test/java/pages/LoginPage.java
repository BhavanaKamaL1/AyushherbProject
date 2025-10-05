package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;


public class LoginPage {
	
	WebDriver driver;

	@FindBy(id="username") 
	WebElement ayname;

	@FindBy(id="password")
	WebElement aypwd;
	
	@FindBy(xpath="/html/body/div[2]/div/div[2]/div/div/div/main/article/div/div/form/p[3]/label/input")
	WebElement checkbox;
	
	@FindBy(xpath="//*[@id=\"post-13\"]/div/div/form/p[3]/button")
	WebElement loginbotton;

	@FindBy(xpath="//*[@id=\"masthead\"]/div/div/section[1]/div/div[3]/div/section/div/div[1]/div/div[2]/div/div/a")
	WebElement aylogin;
	
	@FindBy(xpath="/html[1]/body[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/main[1]/article[1]/div[1]/div[1]/div[1]/ul[1]/li[1]")
	WebElement popup;
	
	@FindBy(xpath="/html[1]/body[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/main[1]/article[1]/div[1]/div[1]/div[1]/ul[1]")
	WebElement clickbutton;
	
	@FindBy(xpath="/html/body/div[2]/div/div[2]/div/div/div/main/article/div/div/form/p[4]/a")
	WebElement lostpwd;
	
	@FindBy(xpath="/html[1]/body[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/main[1]/article[1]/div[1]/div[1]/div[1]/ul[1]/li[1]")
	WebElement pwdpopup;
	
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void clicklogin() {
		aylogin.click();
	}
	
	public void logintitleverification() {
		String actual=aylogin.getText();
		System.out.println("actual: "+actual);
		String expected="Login / Register";
		Assert.assertEquals(actual, expected);
	}

	public void setvalues(String name,String pwd) {;
		ayname.sendKeys(name);
		aypwd.sendKeys(pwd);	
	}
	
	
	public void clickcheckbox() {
		if(!checkbox.isSelected()) {
			checkbox.click();
		}
	}
	
	public void login() {
		loginbotton.click();
	}
	
	public void checkpopup() {
		String actualtitle=popup.getText();
		System.out.println("actual=" +actualtitle);
		String expectedtitle="ERROR: Invalid username. Lost your password?";
		if(actualtitle.equalsIgnoreCase(expectedtitle)) {
			System.out.println("invalid email and password ");
			clickbutton.click();
		}
		else {
			System.out.println("valid email and password");
		}
	}
	
	public void lostpassword(String email) {
		lostpwd.click();
		driver.findElement(By.xpath("//*[@id=\"user_login\"]")).sendKeys(email);
		driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div/div/div/main/article/div/div/form/p[3]/button")).click();
		
		System.out.println("CorrentURL: " +driver.getCurrentUrl());
		String actual=pwdpopup.getText();
		System.out.println("actual: "+actual);
		String expected="Invalid username or email.";
		Assert.assertEquals(actual, expected);
		driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div/div/div/main/article/div/div/div/ul")).click();
	}
	
}
