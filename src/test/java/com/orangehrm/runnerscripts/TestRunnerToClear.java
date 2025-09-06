package com.orangehrm.runnerscripts;

import org.testng.annotations.Test;
import com.orangehrm.genericscripts.BasePage;
import com.orangehrm.utilities.ReadExcel;

public class TestRunnerToClear extends BasePage 
{
	@Test(dataProvider = "excelData", dataProviderClass = ReadExcel.class)
	public void testingCase(String fn, String mn, String ln) 
	{
		db.PIMBtnClick();
		pim.clickaddEmpBtn();
		pim.enterFirstName("Manual");
		pim.clearfirstName();
		pim.enterMiddleName("Testing");
		pim.clearMiddleName();
		pim.enetrLastName("Course");
		pim.clearLastName();

	}
}
