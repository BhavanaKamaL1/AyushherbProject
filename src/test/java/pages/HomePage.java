package pages;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	WebDriver driver;
	
	@FindBy(xpath="/html/body/div[2]/div/div[2]/div/div/div[1]/div/div/div/div[2]/div/rs-module-wrap/rs-module/rs-arrow[1]")
	WebElement arrowbtn;
	
	
//	@FindBy(xpath="/html/body/div[2]/div/header/div/div/section[1]/div/div[2]/div/section/div/div[2]/div/div/div/div/div/div[1]/div/button/span/svg/path")
//	WebElement searchbtn;
	
	@FindBy(xpath="/html/body/div[2]/div/header/div/div/section[1]/div/div[2]/div/section/div/div[2]/div/div/div/div/div/div[1]/div/div[2]/form/input[1]")
	WebElement image;
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	//verify image
	public void imageverification() {
		if(image.isDisplayed()) {
			System.out.println("image is dispalyed");
		}
		else {
			System.out.println("image is not disaplayed");
		}
	}
	
	
	//mouse hover to left arrow button in home button
	public void hover() {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[2]/div/div[2]/div/div/div[1]/div/div/div/div[2]/div/rs-module-wrap/rs-module/rs-arrow[1]")));
		System.out.println("12345");
		Actions act = new Actions(driver);
		act.moveToElement(arrowbtn).perform();
		arrowbtn.click();
		
		
	}
	
	
	//scroll to image and click screenshot of that image
	public void scrollandscreenshot() throws IOException {
		
		//scroll using pixel
		JavascriptExecutor js =(JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,250)", "");
		js.executeScript("window.scrollBy(0,document.body.scrollhigh)");
		
		//take screenshot
		js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div/div/div[11]/div/div/div/section/div/div[1]/div/div/div/img")));
		WebElement img = driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div/div/div[11]/div/div/div/section/div/div[1]/div/div/div/img"));
		File fimg= img.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(fimg, new File("./Screenshot//image.png"));
		System.out.println("taken ss");
		
		driver.findElement(By.xpath("/html/body/div[2]/div/footer/div/div/div/div[2]/div/div[1]/div/div[1]/div/div/a/img")).click();

		
	}
	
	//menu bar elements title
	public void menubaritems() {
		
		System.out.println("Menu bar items");
		List<WebElement> menuitems = driver.findElements(By.xpath("//body/div[@class='opal-wrapper']/div[@id='page']/header[@id='masthead']/div[@class='site-header']/div[@class='elementor elementor-3967']/section[@id='mainHeader']/div[@class='elementor-container elementor-column-gap-default']/div[@class='has_ma_el_bg_slider elementor-column elementor-col-100 elementor-top-column elementor-element elementor-element-53ba308 jltma-glass-effect-no']/div[@class='elementor-widget-wrap elementor-element-populated']/div[@class='elementor-element elementor-element-2314658 elementor-nav-menu__align-left elementor-nav-menu--indicator-classic elementor-nav-menu--dropdown-tablet elementor-nav-menu__text-align-aside elementor-nav-menu--toggle elementor-nav-menu--burger elementor-menu-toggle__align-left jltma-glass-effect-no elementor-widget elementor-widget-opal-nav-menu']/div[1]"));
		
		for(WebElement items:menuitems) {
			
			String titles = items.getText();
			System.out.println("Menu bar items are : "+titles);
		}
		
	}
	
	


	public void responseVerify(String homelinks) throws IOException {                     //response code 
		
	  
		try {
			URL url = new URL(homelinks);
			
			HttpURLConnection  con = (HttpURLConnection)url.openConnection();
			con.connect();
			
			if(con.getResponseCode()==200) {
				System.out.println("valid--- "+homelinks);
			}
			
			else if(con.getResponseCode()==204) {
				System.out.println("No content return---"+homelinks);
			}
			
			else if(con.getResponseCode()==301) {
				System.out.println("Permanent URL change---"+homelinks);
			}
			
			else if(con.getResponseCode()==302) {
				System.out.println("Temporary redirect---"+homelinks);
			}
			
			else if(con.getResponseCode()==304) {
				System.out.println("Cached content used---"+homelinks);
			}
			
			else if(con.getResponseCode()==400) {
				System.out.println("Invalid request--- "+homelinks);
			}
			
			else if(con.getResponseCode()==401) {
				System.out.println("Unauthorized -Authentication needed--- "+homelinks);
			}
			
			else if(con.getResponseCode()==403) {
				System.out.println("Forbidden-Access denied--- "+homelinks);
			}
			
			else if(con.getResponseCode()==404) {
				System.out.println("broken links---"+homelinks);
			}
			else {
				System.out.println("Other Response Code");
			}
			
		} catch (MalformedURLException e) {
			
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	  
	}
	
	public void checkCategorylinks() {
		driver.findElement(By.xpath("/html/body/div[2]/div/footer/div/div/div/div[2]/div/div[2]/div/div[2]/div/nav/ul/li[1]/a/span")).click();
		System.out.println("All Products: "+driver.getTitle());
		driver.findElement(By.xpath("/html/body/div[2]/div/footer/div/div/div/div[2]/div/div[2]/div/div[2]/div/nav/ul/li[2]/a/span")).click();
		System.out.println("Feminine Health: "+driver.getTitle());
		driver.findElement(By.xpath("/html/body/div[2]/div/footer/div/div/div/div[2]/div/div[2]/div/div[2]/div/nav/ul/li[3]/a/span")).click();
		System.out.println("Digestive Support: "+driver.getTitle());
	}
	
	public void checkQuickLinks() {
		driver.findElement(By.xpath("/html/body/div[2]/div/footer/div/div/div/div[2]/div/div[3]/div/div[2]/div/nav/ul/li[1]/a/span")).click();
		System.out.println("FAQ: "+driver.getTitle());
		driver.findElement(By.xpath("/html/body/div[2]/div/footer/div/div/div/div[2]/div/div[3]/div/div[2]/div/nav/ul/li[2]/a/span")).click();
		System.out.println("Shipping & Delivery: "+driver.getTitle());
		driver.findElement(By.xpath("/html/body/div[2]/div/footer/div/div/div/div[2]/div/div[3]/div/div[2]/div/nav/ul/li[3]/a/span")).click();
		System.out.println("Privacy Policy: "+driver.getTitle());
		driver.findElement(By.xpath("/html/body/div[2]/div/footer/div/div/div/div[2]/div/div[3]/div/div[2]/div/nav/ul/li[4]/a/span")).click();
		System.out.println("Terms & Conditions: "+driver.getTitle());
		driver.findElement(By.xpath("/html/body/div[2]/div/footer/div/div/div/div[2]/div/div[3]/div/div[2]/div/nav/ul/li[5]/a/span")).click();
		System.out.println("Refund & Cancellation: "+driver.getTitle());
		driver.findElement(By.xpath("/html/body/div[2]/div/footer/div/div/div/div[2]/div/div[3]/div/div[2]/div/nav/ul/li[6]/a/span")).click();
		System.out.println("Awards: "+driver.getTitle());
	}
	
	
	
}
