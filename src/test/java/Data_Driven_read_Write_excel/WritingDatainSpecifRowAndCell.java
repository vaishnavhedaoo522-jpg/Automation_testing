package Data_Driven_read_Write_excel;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDatainSpecifRowAndCell {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		

		FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfileRandom.xlsx");
		
		XSSFWorkbook workbook=new XSSFWorkbook();
		
		XSSFSheet sheet=workbook.createSheet("Data");
		
		
		XSSFRow row=sheet.createRow(0);
		row.createCell(0).setCellValue("Name");
		row.createCell(1).setCellValue("Rollnum");
		row.createCell(2).setCellValue("Location");
		
		XSSFRow row1=sheet.createRow(1);
		row1.createCell(0).setCellValue("Vaishnav");
		row1.createCell(1).setCellValue(20);
		row1.createCell(2).setCellValue("Pune");
		
		XSSFRow row2=sheet.createRow(2);
		row2.createCell(0).setCellValue("Shubham");
		row2.createCell(1).setCellValue(25);
		row2.createCell(2).setCellValue("Mumbai");
		
		
		workbook.write(file);
		workbook.close();
		file.close();
		

		
		System.out.println("File is creataed.....");
            
	}

}
