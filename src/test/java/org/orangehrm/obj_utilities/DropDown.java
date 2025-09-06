package org.orangehrm.obj_utilities;

import java.util.List;

import org.openqa.selenium.WebElement;

public class DropDown
{
	static WebElement option;
	static List<WebElement> ListOfOptions;
	//SelectOptions
	public static void selectDropdown(WebElement element,Object val)
	{
		if(val instanceof String)
		{
			try
			{
				Object_Utilities.HandllingDropDown(element).selectByValue((String)val);
			}
			catch (Exception e) 
			{
				Object_Utilities.HandllingDropDown(element).selectByVisibleText((String)val);
			}	
		}
		else if(val instanceof Integer)
		{
			Object_Utilities.HandllingDropDown(element).deselectByIndex((int)val);
		}
	}
	
	//DeSelectOptions
	public static void deSelect(WebElement element)
	{
		Object_Utilities.HandllingDropDown(element).deselectAll();
	}
	public static void deSelect(WebElement element,Object val)
	{
		if(val instanceof String)
		{
			try
			{
				Object_Utilities.HandllingDropDown(element).deselectByValue((String)val);
			}
			catch (Exception e) 
			{
				Object_Utilities.HandllingDropDown(element).deselectByVisibleText((String)val);
			}
		}
		else if(val instanceof Integer)
		{
			Object_Utilities.HandllingDropDown(element).deselectByIndex((int)val);
		}
	}
	
	//fetchOptions
	//getOptions
	//getFirstSelectOptions()
	//getAllSelectedOptions()
	
	public static void readOptions(WebElement element, String val)
	{
		switch(val)
		{
			case "FirstSelected":option=Object_Utilities.HandllingDropDown(element).getFirstSelectedOption();
			break;
		
			case "AllSelected":ListOfOptions=Object_Utilities.HandllingDropDown(element).getAllSelectedOptions();
			break;
		
			case "AllOptions":ListOfOptions=Object_Utilities.HandllingDropDown(element).getOptions();
			break;
			
			
			default:System.out.println("Invalid Input");
			break;
		}
	}

}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

