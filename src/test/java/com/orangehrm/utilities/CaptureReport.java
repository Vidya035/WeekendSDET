package com.orangehrm.utilities;

import com.orangehrm.genericscripts.BasePage;
import com.orangehrm.genericscripts.I_ApplicationConstants;

public class CaptureReport extends BasePage implements I_ApplicationConstants
{
	public static String getReportName()
	{
		String reportName=TimeStamp.CurrentTimeStamp()+".html";
		return reportName;
	}
}
