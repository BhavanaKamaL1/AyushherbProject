package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.MenubarItemsPage;

public class MenubarItemsTest extends BaseClass {

	
	@Test(enabled=false)
	public void hoverproduct() {
		MenubarItemsPage menu=new MenubarItemsPage(driver);
		menu.hoverproductmenu();
		
	}
	
	@Test
	public void itemclick() {
		MenubarItemsPage menu=new MenubarItemsPage(driver);
		menu.clickItem();
	}
}
