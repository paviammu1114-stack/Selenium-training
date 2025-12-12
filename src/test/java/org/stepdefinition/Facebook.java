package org.stepdefinition;

import org.pojo.Fbloginpage;
import org.utility.Baseclass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Facebook extends Baseclass {
	
	Fbloginpage f;
	@Given("I launch the chrome browser and maximize window")
	public void i_launch_the_chrome_browser_and_maximize_window() {
		launchBrowser();
		WindowMaximize();
	}
	
	@Given("I open the Facebook URL")
	public void i_open_the_facebook_url() {
		launchUrl("https://www.facebook.com/");
	    
	}
	
	@When("I enter valid username in email field")
	public void i_enter_valid_username_in_email_field() {
       f = new Fbloginpage();
       passText("seleniuminmakes@gmail", f.getEmail());
	    }
	
	@When("I enter invalid password in password field")
	public void i_enter_invalid_password_in_password_field() {
		f = new Fbloginpage();
		passText(" ", f.getPassword());

	    }
	@When("I click the login button")
	public void i_click_the_login_button() {
		f = new Fbloginpage();
		clickBtn(f.getLoginbtn());
	    
	}
	@Then("I should verify navigation to the home page or not")
	public void i_should_verify_navigation_to_the_home_page_or_not() {
		System.out.println("check login credentials");
	    
	}
	@Then("I close the browser")
	public void i_close_the_browser() {
		closeEntireBrowser();
	    
	}



	
	

}
