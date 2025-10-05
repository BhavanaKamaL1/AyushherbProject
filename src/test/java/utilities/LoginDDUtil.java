//package utilities;
//
//import java.io.File;
//import java.io.FileInputStream;
//
//import org.apache.poi.ss.usermodel.CellType;
//import org.apache.poi.xssf.usermodel.XSSFCell;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//
//public class LoginDDUtil {
//	
//public static String getCellValue(String x1, String sheet,int r,int c) {
//		
//		
//		try {
//			
//			
//			File f=new File(x1);
//			FileInputStream fi=new FileInputStream(f);
//			XSSFWorkbook wb=new XSSFWorkbook(fi);
//			XSSFCell cell = (XSSFCell)wb.getSheet(sheet).getRow(r).getCell(c);
//			
//			if(cell.getCellType()==CellType.STRING) {
//				return cell.getStringCellValue();
//			}
//			else {
//				return cell.getRawValue();						
//			}
//		}
//		catch(Exception e) {
//			return "";
//		}
//	}
//
//	public static int getRowCount(String x1, String sheet) {
//		try {
//			File file=new File(x1);
//			FileInputStream finput=new FileInputStream(file);
//			XSSFWorkbook workbook=new XSSFWorkbook(finput);
//			
//			return workbook.getSheet(sheet).getLastRowNum();
//			
//		}
//		catch(Exception e) {
//			
//			return 0;
//			
//		}
//
//}
//
//}
//	