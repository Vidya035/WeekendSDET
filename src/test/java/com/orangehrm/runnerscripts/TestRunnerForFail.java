package com.orangehrm.runnerscripts;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangehrm.genericscripts.BasePage;
import com.orangehrm.utilities.ReadExcel;

public class TestRunnerForFail extends BasePage 
{
	@Test(dataProvider = "UserData", dataProviderClass = ReadExcel.class)
	public void testingCase(String fn, String mn, String ln) 
	{
		db.PIMBtnClick();
		pim.clickaddEmpBtn();
		pim.enterFirstName(fn);
		pim.enterMiddleName(mn);
		pim.enetrLastName(ln);
		pim.clicksaveBtn();
		Assert.fail();
		
		System.out.println("Running Fail Test Runner");	
		
		// Step 4: Validation (Verify employee name after saving)
//	    String expectedName = fn + " " + mn + " " + ln; 
//	    String actualName = pim.getProfileHeaderName(); // <-- Create a method in PIMPageObjects.java
//	    Assert.assertEquals(actualName.trim(), expectedName.trim(), "Employee name mismatch!");
	}
	
}
	