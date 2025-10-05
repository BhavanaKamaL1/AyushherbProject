package tests;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.apache.poi.xssf.usermodel.XSSFSheet;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.AccountPage;
import utilities.Excelutil;

public class AccountTest extends BaseClass {
	
	
	@Test
	public void accounttest() throws Exception {
		AccountPage acc = new AccountPage(driver);
		acc.account();
		

		//String x1 = "E:\\\\SoftwareTesting\\\\ApacheFblogin.xlsx";
		String x1 = "E:\\\\SoftwareTesting\\\\AyushDDT.xlsx";
		String Sheet = "Sheet1";
		
		int rowCount = Excelutil.getRowCount(x1, Sheet);
		
		
		for(int i = 1;i<=rowCount;i++) {
			
			String UserName=Excelutil.getCellValue(x1, Sheet, i, 0);
			System.out.println("username---"+UserName);
			String email=Excelutil.getCellValue(x1, UserName, i, 0);
			System.out.println("password---"+email);
			acc.accountDDT(UserName, email);
			acc.clickreg();
		}
	
	}
	

}
