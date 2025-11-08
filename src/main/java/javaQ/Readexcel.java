package javaQ;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;



public class Readexcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String filepath = "./target/SampleExcel.xlsx";
		System.out.println(getcellvalue(filepath,"Sheet1", 1, 1));	
	}

	public static String getcellvalue(String filepath, String Sheet, int rowvalue,int column) throws IOException {
		File file = new File(filepath);
		FileInputStream fis = new FileInputStream(file);
		Workbook workbook = new XSSFWorkbook(fis);
		Sheet sheet = workbook.getSheet("Sheet1");
		Row Row = sheet.getRow(rowvalue);
		Cell cell = Row.getCell(column);
		return cell.getStringCellValue();
//		int rowcount = sheet.getLastRowNum();
//		int columncount = sheet.getRow(0).getLastCellNum();
//		Object celldata[][] = new Object[rowcount][columncount];
	}
}
