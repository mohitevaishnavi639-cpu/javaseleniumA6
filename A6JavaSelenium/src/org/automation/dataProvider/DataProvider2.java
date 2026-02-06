package org.automation.dataProvider;

import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider2 {
	@DataProvider(name="invalidcreds")
	public String[][] invalid logincreds()
	{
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
	    	return creds;
	    }
	    
	   @Test(dataProvider ="invalidcreds" ,dataProviderClass=org.automation.dataProvider.DataProvider2.class)
	   public void invalidLogin(String email, String password)
	   {
		   WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://demowebshop.tricentis.com/");
			
			driver.findElement(By.linkText("Log in")).click();
			Thread.sleep(500);
			driver.findElement(By.id("Email")).sendKeys(email);
			Thread.sleep(500);
			driver.findElement(By.id("Password")).sendKeys(password);
			Thread.sleep(500);
			driver.findElement(By.xpath("//input[@value='Log in']")).click();
			Thread.sleep(1000);
			driver.quit();
	   }
	}

 
