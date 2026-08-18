
package Data_Driven_read_Write_excel;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import javax.sound.midi.SysexMessage;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFFirstFooter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class nwq {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
              
		// Excelfile ---- workbook ----Sheet ---Rows----cells
		FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\testdata\\data.xlsx");
	
             XSSFWorkbook workbook=new XSSFWorkbook(file);
		
		XSSFSheet  sheet=workbook.getSheet("Sheet1");  //	XSSFSheet  sheet=workbook.getSheetAt(0);
		
		
		 XSSFRow row = sheet.getRow(0);

		String name = row.getCell(0).getStringCellValue();
		String city = row.getCell(1).getStringCellValue();
	
		System.out.println(name);
		System.out.println(city);
		
		
		workbook.close();
		file.close();
		
	}}


