package org.pojo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.utility.Baseclass;

public class Signinpojo extends Baseclass {

	 public Signinpojo() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@data-testid='open-registration-form-button']")
	private WebElement createNewAcc;

	@FindBy(xpath = "(//input[@type='text'])[1]")
	private WebElement firstNameTextBoax;

	@FindBy(name = "lastname")
	private WebElement secondNameTextBox;

	@FindBy(name = "reg_email__")
	private WebElement mobileoremailTextBox;

	@FindBy(name = "reg_passwd__")
	private WebElement newpasswordbox;

	// getters

	public WebElement getCreateNewAcc() {
		return createNewAcc;
	}

	public WebElement getFirstNameTextBoax() {
		return firstNameTextBoax;
	}

	public WebElement getSecondNameTextBox() {
		return secondNameTextBox;
	}

	public WebElement getMobileoremailTextBox() {
		return mobileoremailTextBox;
	}

	public WebElement getNewpasswordbox() {
		return newpasswordbox;
	}

}
