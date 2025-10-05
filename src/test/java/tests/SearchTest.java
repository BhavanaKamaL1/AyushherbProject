package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.SearchPage;

public class SearchTest extends BaseClass{
	
	@Test(priority=1)
	public void searchproducts() {
		SearchPage searchtest = new SearchPage(driver);
		searchtest.searchproduct();
		searchtest.addCount(2);
		searchtest.clickAddtoCart();
	}

}
