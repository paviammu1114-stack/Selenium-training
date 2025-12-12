package org.stepdefinition;

import org.pojo.Fbloginpage;
import org.utility.Baseclass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CombinationofFb extends Baseclass {
	
	Fbloginpage f;
	@Given("User has to launch the browser and maximize the window")
	public void user_has_to_launch_the_browser_and_maximize_the_window() {
		launchBrowser();
		WindowMaximize();
	   	}
	
	@When("User has to hit the facebook url")
	public void user_has_to_hit_the_facebook_url() {
		launchUrl("https://www.facebook.com/");
	    
	}
	
	@When("User has to pass the data {string} in email feild")
	public void user_has_to_pass_the_data_in_email_feild(String em) {
		f = new Fbloginpage();
		passText(em, f.getEmail());
	   
	}
	@When("User has to pass the data {string} in password field")
	public void user_has_to_pass_the_data_nancy_in_password_field(String pass) {
		f = new Fbloginpage();
		passText(pass, f.getPassword());
	    
	}
	@When("User has to click login button")
	public void user_has_to_click_login_button() {
		f = new Fbloginpage();
		clickBtn(f.getLoginbtn());
	   
	}
	@Then("User has to close the browser")
	public void user_has_to_close_the_browser() {
		closeEntireBrowser();
		
	   	}


}
