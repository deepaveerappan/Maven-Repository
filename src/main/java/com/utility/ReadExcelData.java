package com.utility;

import java.io.File;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData {
	
	
	 public static String getParticularCellData( int rowValue,int columnValue){
		 
		  String data=null;
		   
		 try { 
			 File file = new File("C:\\Users\\user\\Downloads\\test.xlsx");
		  //syntax  WorkBook ref = new XSSWorkBook
		  Workbook book = new XSSFWorkbook(file);
		  Sheet sheet = book.getSheet("Sheet1");
		  Row row = sheet.getRow(rowValue);
		  Cell cell = row.getCell(columnValue);
		  //Dataformatter--------> convert the cell into string datatype
		  DataFormatter dataformat = new DataFormatter();
		   data = dataformat.formatCellValue(cell);
		 
		  
		 }catch(Exception e) {
			 System.out.println(e);
		 }
		 
		 return data;
		 }
	 
	 
	 
	 public static void getAllData() {
		 
		 try {
			 
			 File file = new File("C:\\Users\\user\\Downloads\\DataDriven_IPT.xlsx");
			 
			 Workbook book = new XSSFWorkbook(file);
			 
			 Sheet sheet=book.getSheet("Sheet1");
			 
			 int lastRowno=sheet.getLastRowNum();
			 System.out.println("No of rows: "+lastRowno);
			 
			 int lastcellno = sheet.getRow(0).getLastCellNum();
			 System.out.println("No of columns: "+lastcellno);
			 
			 for (int i = 1; i <= lastRowno; i++) {
				Row row = sheet.getRow(i);
				for (int j = 0; j < lastcellno; j++) {
					Cell cell = row.getCell(j);
					DataFormatter dataformat = new DataFormatter();
					String data = dataformat.formatCellValue(cell);
					System.out.println(data);
				} 
			}
			 
		
		 }catch(Exception e) {
			 e.printStackTrace();
		 }
		 
	 }
	 
	 public static void main(String[] args) {
		getAllData();
	}
	 
	
}
