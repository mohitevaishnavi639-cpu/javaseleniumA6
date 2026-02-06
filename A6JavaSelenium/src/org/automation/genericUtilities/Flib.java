package org.automation.genericUtilities;

import java.io.File;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import static org.automation.genericUtilities.FrameWorkConstants.*;

/**
 * The Class Flib is mainly used to interact with the File and Fetch the Test data needed for Automating Application
 * 
 * @author DELL
 * 
 */
public class Flib {
	private static final String PROPERTY_PATH = null;

	/**
	 * This method accepts the Key and it will fetch the value of the respective key in the given properties file
	 * @param key[String]
	 * @return value[String]
	 * @throws java.io.IOException
	 */
	public static String getWorkbookCellValue(String key) 
	{
		File file = new File(PROPERTY_PATH);
		FileInputStream fis = null;
		try {
			fis = new FileInputStream(file);
		}
		catch(FileNotFoundException e){
			e.printStackTrace();
			}
		Properties prop = new Properties();
		try {
			prop.load(fis);
		}
		catch(java.io.IOException e){
			e.printStackTrace();
		}
		String value = prop.getProperty(key);
		return value;
	}
	
	/**
	 * This method accepts the sheetName,rowIndex,cellIndex to fetch a cell value
	 * from the given workbook
	 * 
	 * @param sheetName[Sheet]
	 * @param rowIndex[int]
	 * @param cellIndex[int]
	 * @return string
	 */
		public static String getWorkbookCellValue(String sheetName,int rowIndex,int cellIndex)
		{
			File file = new File(EXCEL_PATH);
			FileInputStream fis = null;
			Workbook wb = null;
			try {
				fis = new FileInputStream(file);
				wb = WorkbookFactory.create(fis);
			}
			catch(FileNotFoundException e) {
				e.printStackTrace();
			}
			catch(IOException e)
			{
				e.printStackTrace();
			}
			catch(EncryptedDocumentException e) {
				e.printStackTrace();
			}
		   String value = wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex).toString();	
			return value;
	}

	public static String getPropertyValue(String string) {
		// TODO Auto-generated method stub
		return null;
	}
}

	



