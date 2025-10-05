package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.LoginPage;


public class LoginTest extends BaseClass {
	
	
	@Test(priority=1)
	public void testlogin() throws Exception {
		
		LoginPage logintest = new LoginPage(driver);
		logintest.clicklogin();
		logintest.logintitleverification();
		logintest.setvalues("b@gmail.com", "bella@123");
		logintest.clickcheckbox();
		logintest.login();
		logintest.checkpopup();
	}
	
	@Test(priority=2)
	public void checklostpassword() {
		LoginPage logintest = new LoginPage(driver);
		logintest.clicklogin();
		logintest.lostpassword("b@gmail.com");
	}
}
