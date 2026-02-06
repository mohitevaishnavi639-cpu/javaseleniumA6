package org.automation.dataProvider;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class TooReadMultipleDataFromExcel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./TestData/DWS.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet("invalidcreds");
	    int rowCount = sheet.getPhysicalNumberofRows()-1;
	    System.out.println(rowCount);
	    int cellCount=sheet.getrow(1).getPhysicalNumberofCells();
	    System.out.println(cellCount);
	    
	    String [] []data=new String [rowCount] [cellCount];
	    
	    for(int i=1;i<=rowCount;i++)
	    {
	    	for(j=0;j<cellCount;j++)
	    	{
	    		creds [i-1] [j] =sheet.getRow(i).getCell(j).toString();
	    	}
	    }
	    for(String [] arr : creds)
	    {
	    	for(String data : arr)
	    	{
	    		System.out.print(data+" ,");
	    	}
	    }
	    System.out.println();
	}

}
