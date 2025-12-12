package org.pojo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.utility.Baseclass;

public class Fbloginpage extends Baseclass{
	// 1. Non Paramiterized constructor (this link to Webdriver so test class can 
	// - access and use its elements)
   public Fbloginpage() {
	PageFactory.initElements(driver, this);
}

//2.private webelements 
// instead of webelement email = driver.findelement(By.id("email");
// we use this annotation 
@FindBy(id="email")
private WebElement email;
	 
//@FindAll({
//	@FindBy(xpath= "//input[@id='email']"),
//	@FindBy(xpath= "//input[@name='email']"),
//	@FindBy(xpath= "//input[@data-testid='royal-email']")
//	})	
//private WebElement varRef;

@FindBy(id = "pass")
private WebElement password;

@FindBy(name="login")
private WebElement loginbtn;

//3. getters to access Webelements from this page class to test class
//public WebElement getVarRef() {
//	return varRef;
//}

public WebElement getPassword() {
	return password;
}

public WebElement getLoginbtn() {
	return loginbtn;
}
public WebElement getEmail() {
return email;
}
//
//public WebElement getPassword() {
//	return password;
//}
//
//public WebElement getLoginbtn() {
//	return loginbtn;
//}

}


	


