package org.automation.TestNGFramework;

import java.io.File;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import zmq.ZError.IOException;

public class MyListener extends BaseTest implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log("[TestCase"+result.getName()+"has started]",true);
	}

	@Override 
	public void onTestSuccess(ITestResult result) {
		Reporter.log("[TestCase"+result.getName()+"has successfully executed]",true);
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		String ldt = LocalDateTime.now().toString();
		String dateTime = ldt.replaceAll(":","-");
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src =ts.getScreenshotAs(OutputType.FILE);
		File dest= new File("/A6JavaSelenium/Test Data/ErrorShots"+result.getName()+dateTime+".png");
		try {
			FileHandler.copy(src, dest);
		} catch (java.io.IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log("[TestCase"+result.getName()+"has skipped]",true);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		Reporter.log("[TestCase"+result.getName()+"has failed wih some sucess percentage]",true);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		Reporter.log("[TestCase"+result.getName()+"has failed due to timeout]",true);
	}

	@Override
	public void onStart(ITestContext context) {
		Reporter.log("<test>"+context.getName()+"has started]",true);
	}

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("<test>"+context.getName()+"has finished]",true);
	}
	
	
		
	}


