package com.orangehrm.genericscripts;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.orangehrm.utilities.CaptureDefects;
import com.orangehrm.utilities.CaptureReport;

public class EventListerers implements ITestListener,I_ApplicationConstants
{
	
	ExtentSparkReporter reporter;
	ExtentReports reports;
	
	public void onStart(ITestContext context)
	{
		try
		{
			reporter=new ExtentSparkReporter(ExtentReports +context.getName()+CaptureReport.getReportName());
		}
		catch(Exception e)
		{
			e.printStackTrace();
		
		}
		reporter.config().setDocumentTitle("OrangeHrmSuite1");
		reporter.config().setReportName("RegressionSuite");
		reports=new ExtentReports();
		reports.attachReporter(reporter);
		System.out.println("The suite named " + context.getName() + "excution is started");
		
	}

	public void onFinish(ITestContext context)
	{
		reports.flush();
		System.out.println("The suite named " + context.getName() + "excution is completed");
	}

	public void onTestStart(ITestResult result) 
	{
		ExtentTest test=reports.createTest(result.getName());
		test.log(Status.INFO,result.getName()+"excution is started");
		System.out.println("The suite named " + result.getName() + "excution is started");
	}

	public void onTestSuccess(ITestResult result) 
	{	
		ExtentTest test=reports.createTest(result.getName());
		test.log(Status.PASS,result.getName()+"excution is success");
		System.out.println("The suite named " + result.getName() + "excution is success");
	}

	public void onTestFailure(ITestResult result)
	{
		ExtentTest test=reports.createTest(result.getName());
		test.log(Status.FAIL,result.getName()+"excution is Failed");
		System.out.println("The suite named " + result.getName() + "excution is failed");
		try 
		{
			CaptureDefects.getDefect(result.getName());

		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	public void onTestSkipped(ITestResult result) 
	{
		ExtentTest test=reports.createTest(result.getName());
		test.log(Status.SKIP,result.getName()+"excution is skipped");
		System.out.println("The suite named " + result.getName() + "excution is skipped");
	}
}
