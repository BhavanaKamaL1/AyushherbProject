package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.BookingPage;

public class BookingTest extends BaseClass{

	@Test
	public void bookProductTest() {
		
		BookingPage booking = new BookingPage(driver);
		booking.bookProduct();
		booking.validatePhoneField();
		booking.checkandFillform();
		booking.clickPaymentCancel("Wish to pay through another payment mode");
		
	}
}
