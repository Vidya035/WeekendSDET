package com.orangehrm.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.orangehrm.utilities.PageInitializer;

public class DashBoardPageObjects extends PageInitializer {

	// Step 1: Declaration
	@FindBy(xpath = "//p[@class='oxd-userdropdown-name']")
	private WebElement profileMenu;

	@FindBy(linkText = "Logout")
	private WebElement logoutBtn;

	@FindBy(xpath = "(//span[.='PIM'])[1]")
	private WebElement PIMbutton;

	public DashBoardPageObjects(WebDriver driver) {
		super(driver);
	}

	public void profileMenu() {
		profileMenu.click();
	}

	public void logoutOption() {
		logoutBtn.click();
	}

	public void PIMBtnClick() {
		PIMbutton.click();
	}

}
