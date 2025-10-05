package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountPage {

	WebDriver driver;
	
	@FindBy(xpath="//body/div[@class='opal-wrapper']/div[@id='page']/header[@id='masthead']/div[@class='site-header']/div[@class='elementor elementor-3967']/section[@class='has_ma_el_bg_slider elementor-section elementor-top-section elementor-element elementor-element-5589ccb elementor-section-content-middle elementor-section-stretched elementor-hidden-tablet elementor-hidden-mobile elementor-section-boxed elementor-section-height-default elementor-section-height-default jltma-glass-effect-no']/div[@class='elementor-container elementor-column-gap-default']/div[@class='has_ma_el_bg_slider elementor-column elementor-col-33 elementor-top-column elementor-element elementor-element-b864381 jltma-glass-effect-no']/div[@class='elementor-widget-wrap elementor-element-populated']/section[@class='has_ma_el_bg_slider elementor-section elementor-inner-section elementor-element elementor-element-1c98d51 elementor-section-content-middle elementor-section-boxed elementor-section-height-default elementor-section-height-default jltma-glass-effect-no']/div[@class='elementor-container elementor-column-gap-default']/div[@class='has_ma_el_bg_slider elementor-column elementor-col-50 elementor-inner-column elementor-element elementor-element-46312d8 jltma-glass-effect-no']/div[@class='elementor-widget-wrap elementor-element-populated']/div[@class='elementor-element elementor-element-edac2ce elementor-widget__width-auto elementor-align-center jltma-glass-effect-no elementor-widget elementor-widget-opal-account']/div[@class='elementor-widget-container']/div[@class='site-header-account']/a[1]")
	WebElement register;
	
	@FindBy(xpath="/html[1]/body[1]/div[2]/div[1]/header[1]/div[1]/div[1]/section[1]/div[1]/div[3]/div[1]/section[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/span[2]/a[1]")
	WebElement createAc;
	
	public AccountPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void account() {
		
		Actions act = new Actions(driver);
		act.moveToElement(register).perform();
		
		createAc.click();

	}
	
	public void accountDDT(String usrname,String mail) {
		
		Actions act = new Actions(driver);
		act.moveToElement(register).perform();
		
		createAc.click();
		driver.findElement(By.xpath("/html/body/div/form/p[1]/input")).clear();
		driver.findElement(By.xpath("/html/body/div/form/p[1]/input")).sendKeys(usrname);
		driver.findElement(By.xpath("/html/body/div/form/p[2]/input")).clear();
		driver.findElement(By.xpath("/html/body/div/form/p[2]/input")).sendKeys(mail);
	}
	
	public void clickreg() {
		driver.findElement(By.xpath("/html/body/div/form/p[4]/input")).click();
	}
	
	

}
