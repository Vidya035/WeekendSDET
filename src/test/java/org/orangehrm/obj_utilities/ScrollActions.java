package org.orangehrm.obj_utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ScrollActions 
{
	public static void scrollIntoElement(WebDriver driver,WebElement ele)
	{
		Object_Utilities.JavascriptExecutor(driver).executeScript("argument[0].scrollIntoView()", ele);
	}
	public static void scrollIntoElement(WebDriver driver,WebElement ele,int x,int y)
	{
		Object_Utilities.JavascriptExecutor(driver).executeScript("window.scrollBy("+x+","+y+")");
	}
	public static void scrollBottomOfPage(WebDriver driver)
	{
		Object_Utilities.JavascriptExecutor(driver).executeScript("window.scrollBy(0,document.body.scrollByHeight)");
	}
	public static void scrollTopOfPage(WebDriver driver)
	{
		Object_Utilities.JavascriptExecutor(driver).executeScript("window.scrollBy(0,-document.body.scrollByHeight)");
	}
}
