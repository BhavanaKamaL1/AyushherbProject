package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MenubarItemsPage {

	WebDriver driver;
	@FindBy(xpath="/html/body/div[2]/div/header/div/div/section[2]/div/div/div/div/div/nav[1]/ul/li[2]/a/span[1]")
	WebElement healthcarebtnhover;
	
	@FindBy(xpath="//ul[@id='menu-all-category']//span[@class='menu-title'][normalize-space()='Cardiac Support']")
	WebElement cardiacsprtbtn;
	
	
	//page constructor with page factory
	public MenubarItemsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	//check menubar items are clickable or not
	
	public void clickItem() {
		driver.findElement(By.xpath("/html/body/div[2]/div/header/div/div/section[2]/div/div/div/div/div/nav[1]/ul/li[2]/a/span[1]")).click();
		System.out.println("clicked to products");
		
//		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html[1]/body[1]/div[2]/div[1]/header[1]/div[1]/div[1]/section[2]/div[1]/div[1]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[3]/a[1]/span[1]")));
//		driver.findElement(By.xpath("//a[@id='sm-17588521653754177-3']//span[@class='menu-title'][normalize-space()='Extracts']")).clear();
//		System.out.println("clicked to extracts");
		
		driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/header[1]/div[1]/div[1]/section[2]/div[1]/div[1]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[1]")).click();
		driver.navigate().back();
		System.out.println("clicked to about");
		
		driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/header[1]/div[1]/div[1]/section[2]/div[1]/div[1]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[5]/a[1]/span[1]")).click();
		driver.navigate().back();
		System.out.println("clicked to events");
		
		driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/header[1]/div[1]/div[1]/section[2]/div[1]/div[1]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[6]/a[1]/span[1]")).click();
		driver.navigate().back();
		System.out.println("clicked to blog");
		
		driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/header[1]/div[1]/div[1]/section[2]/div[1]/div[1]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[7]/a[1]/span[1]")).click();
		driver.navigate().back();
		System.out.println("clicked to contacts");
		
		driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/header[1]/div[1]/div[1]/section[2]/div[1]/div[1]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[8]/a[1]/span[1]")).click();
		driver.navigate().back();
		System.out.println("Clicked to ayush panchacarma");
		
		driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/header[1]/div[1]/div[1]/section[2]/div[1]/div[1]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[9]/a[1]/span[1]")).click();
		driver.navigate().back();
		System.out.println("completed");
	}
	
	//hover to product title
	
	public void hoverproductmenu() {																
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated
				(By.xpath("/html[1]/body[1]/div[2]/div[1]/header[1]/div[1]/div[1]/section[2]/div[1]/div[1]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[2]/a[1]/span[1]")));
		
		Actions act = new Actions(driver);
		act.moveToElement(healthcarebtnhover).perform();
		
		System.out.println("hover to healthcare");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		cardiacsprtbtn.click();
		driver.navigate().back();
	}

}
