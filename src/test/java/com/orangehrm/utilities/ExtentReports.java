package com.orangehrm.utilities;

import com.orangehrm.genericscripts.I_ApplicationConstants;

public class ExtentReports implements I_ApplicationConstants
{
	public static String getReportName()
	{
		String reportName=TimeStamp.CurrentTimeStamp()+".html";
		return reportName;
		
		
		
	}
	

}
