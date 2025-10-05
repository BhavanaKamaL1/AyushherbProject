package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class SearchPage {

	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"ajaxsearchlite1\"]/div/div[2]/form/input[1]")
	WebElement search;
	
	public SearchPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	//search bar testing

		public void searchproduct() {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			search.sendKeys("herbal extracts");
			//searchbtn.click();
			driver.findElement(By.xpath("/html/body/div[9]/div/div/div[2]/div[1]/h3/a/span")).click();
				
		}
		
		//click + to add item count
		public void addCount(int count) {
			WebElement plusbutton = driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div/div/div/main/div[2]/div[2]/div/form/div/input[3]"));
			
			JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("arguments[0].scrollIntoView();", driver.findElement
					(By.xpath("/html/body/div[2]/div/div[2]/div/div/div/main/div[2]/div[2]/div/h1")));
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[2]/div/div[2]/div/div/div/main/div[2]/div[2]/div/h1")));
			
			for(int i=1;i<count;i++) {
				plusbutton.click();
			}
			System.out.println("count= "+count);
		}
		
		
		//add to cart
		public void clickAddtoCart() {
			driver.findElement(By.xpath("//*[@id=\"product-6818\"]/div[2]/div/form/button[1]")).click();
			driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div/div/div/main/div[1]/div/a")).click();
			driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div/div/div/main/article/div/div/form/table/tbody/tr[1]/td[1]/a")).click();		
			driver.findElement(By.xpath("/html/body/div[2]/div/div[1]/div/div/div/div[2]/span/a/span")).click();
		
		}
			
}



