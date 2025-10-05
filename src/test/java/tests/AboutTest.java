package tests;


import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;


import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.AboutPage;

public class AboutTest extends BaseClass{
	
	

	@Test
	public void abouttest() {
		AboutPage about=new AboutPage(driver);
		about.checkabout();
		System.out.println("Email added");
		about.enlargedetails();
	}
	
	
	@Test(dependsOnMethods= {"abouttest"})
	public void emailddt() throws IOException {
		
		AboutPage about=new AboutPage(driver);
		
//		File f = new File("E:\\testingdatas\\TestDatas.xlsx");
//		FileInputStream fi = new FileInputStream(f);
//		XSSFWorkbook wb = new XSSFWorkbook(fi);
//		XSSFSheet fs = wb.getSheet("Sheet1");
//		System.out.println("count = "+fs.getLastRowNum());
//		
//		for(int i=1;i<=fs.getLastRowNum();i++) {
//			
//			String email = fs.getRow(i).getCell(0).getStringCellValue();
//			System.out.println("email= "+email);
			
			
			about.emailpass();
			about.clicksubmit();
			
		//}
		
	}
	
	

}
