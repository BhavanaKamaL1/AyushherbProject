package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.UnexpectedTagNameException;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BookingPage {

	WebDriver driver;
	
	 By shopnow=By.xpath("/html/body/div[2]/div/div[2]/div/div/div[1]/div/div/div/div[2]/div/rs-module-wrap/rs-module/rs-slides/rs-slide[1]/rs-layer-wrap[1]/rs-loop-wrap/rs-mask-wrap/rs-layer");
	 By product=By.xpath("/html/body/div[2]/div/div[2]/div/div/div/main/article/div/div/section[1]/div/div/div/div[2]/div/div/ul/li[1]/div/div[2]/a");
	 By addcart=By.xpath("//button[@name='add-to-cart']");
	 By viewcart=By.xpath("/html/body/div[2]/div/div[2]/div/div/div/main/div[1]/div/a");
	 By processbooking=By.xpath("//a[@class='checkout-button button alt wc-forward']");
	 By paybtn=By.xpath("/html/body/div[2]/div/div[2]/div/div/div/main/article/div/div/form[2]/div/div[2]/div/div/div/div/button");
	 
	 
	 @FindBy(name="billing_first_name") 
	 WebElement firstname;
	 @FindBy(name="billing_last_name") 
	 WebElement lastname;
	 @FindBy(name="billing_address_1") 
	 WebElement address1;
	 @FindBy(name="billing_address_2") 
	 WebElement address2;
	 @FindBy(name="billing_city") 
	 WebElement city;
	 @FindBy(id="select2-billing_state-container") 
	 WebElement state;
	 @FindBy(name="billing_postcode") 
	 WebElement pincode;
	 @FindBy(name="billing_phone") 
	 WebElement phone;
	 @FindBy(name="billing_email") 
	 WebElement email;
	 @FindBy(id = "omnisend_newsletter_checkbox")
	 WebElement newsOffersCheckbox; // optional
	 @FindBy(id = "ship-to-different-address-checkbox")
	 WebElement shipToDifferentAddressCheckbox; // optional

	 @FindBy(name = "order_comments")
	 WebElement orderNotes; // optional
	 
		
	public BookingPage(WebDriver driver) {
		this.driver=driver;
	    PageFactory.initElements(driver, this);
	}


	public void bookProduct() {
		driver.findElement(shopnow).click();
		driver.findElement(product).click();
		driver.findElement(addcart).click();
		driver.findElement(viewcart).click();
		driver.findElement(processbooking).click();
	}
	
	public void checkandFillform() {

		
		//check manadatory fields are empty or not
		 boolean isFirstNameEmpty = firstname.getAttribute("value").trim().isEmpty();
	     boolean isLastNameEmpty = lastname.getAttribute("value").trim().isEmpty();
	     boolean isAddress1Empty = address1.getAttribute("value").trim().isEmpty();
	     boolean isCityEmpty = city.getAttribute("value").trim().isEmpty();
	     boolean isPostcodeEmpty = pincode.getAttribute("value").trim().isEmpty();
	     boolean isPhoneEmpty = phone.getAttribute("value").trim().isEmpty();
	     boolean isEmailEmpty = email.getAttribute("value").trim().isEmpty();
	     
	     if(isFirstNameEmpty || isLastNameEmpty || isAddress1Empty || isCityEmpty || isPostcodeEmpty || isPhoneEmpty || isEmailEmpty ) {
	    	 System.out.println("Mandatory fields are empty, fill all fields..");
	    	 sendvalues();
	    	 
	    	 
	     }
	     else {
	    	 System.out.println("All mandatory fields are filled!");
	     }
		
	     
	     driver.findElement(paybtn).click();
	     System.out.println("Payment proceed successfully");
	}


	//pass values to mandatory fields
	private void sendvalues() {
		firstname.clear();
		firstname.sendKeys("Naira");
		lastname.clear();
		lastname.sendKeys("josh");
		address1.clear();
		address1.sendKeys("No20-house zybuilding");
		city.clear();
		city.sendKeys("chennai");
		
		//state.click();
		//Select stateSelect=new Select(state);
		//stateSelect.selectByVisibleText("Tamil Nadu");
		//stateSelect.
		selectState("Tamil Nadu");
		
		pincode.clear();
		pincode.sendKeys("123456");
		phone.clear();
		phone.sendKeys("1234567654");
		email.clear();
		email.sendKeys("naira@gmail.com");
		
		checkboxClick(); //click the news and offers checkbox method
		
	}
	
	  //method to select state from searchable dropdown
    public void selectState(String stateName) {
        try {
            //click the dropdown container
        	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
            wait.until(ExpectedConditions.elementToBeClickable(state)).click();

            //wait for the search box to appear
            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@role='combobox']")));
            searchBox.sendKeys(stateName);

            //wait for the results to appear
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(@class, 'select2-results__option') and text()='" + stateName + "']")));
            option.click();
            System.out.println("Selected state: " + stateName);

        } catch (Exception e) {
            System.out.println("Could not select state: " + stateName);
            e.printStackTrace();
        }
    }
    
    //check box marking after fill all mandatory fields
    public void checkboxClick() {
    	if(newsOffersCheckbox.isDisplayed()) {
    		newsOffersCheckbox.click();
    	}
    }
    
    
    //phone number validation check using boundary value analysis
    public void validatePhoneField() {
    	phone.clear();
    	phone.sendKeys("9866546");
    	if(phone.getAttribute("value").length()<10) {
    		System.out.println("Less than 10 digits.");
    	}
    	
    	phone.clear();
    	phone.sendKeys("1234567654343");
    	if(phone.getAttribute("value").length()>10) {
    		System.out.println("Greater than 10 digits.");
    	}
    	
    	phone.clear();
    	phone.sendKeys("asds123jhfd");
    	if(!phone.getAttribute("value").matches("sd")) {
    		System.out.println("phone field rejects alphabets");
    	}else {
    		System.out.println("Phone filed accepts alphabets");
    	}
    	
    	phone.clear();
    	phone.sendKeys("1234654565");
    	if(phone.getAttribute("value").length()==10) {
    		System.out.println("Phone number accepted");
    	}
    }
    
    public void clickPaymentCancel(String reason) {
    	try{
    	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
    	
    	WebElement cancel = driver.findElement(By.xpath("/html/body/form[1]/div[14]/div/div/div/div[2]/div[2]/div[3]/div[57]/a[1]"));
    	cancel.click();
    	System.out.println("Clicked cancel payment button");
    	
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("cancel-feedbacks")));
    	
    	WebElement cancelReason = driver.findElement(By.xpath("//input[@name='cancel-feedbacks' and @value='" + reason + "']"));
    	
    	if(!cancelReason.isEnabled()) {
    		cancelReason.click();
            System.out.println("Selected cancel reason: " + reason);
    	}
    	driver.findElement(By.id("//*[@id=\"cancel-transaction-btn\"]")).click();
    	}
    	catch(Exception e) {
    		System.out.println("Error is : "+e.getMessage());
    	}
    }
}


