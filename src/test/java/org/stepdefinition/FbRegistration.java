package org.stepdefinition;
import java.util.List;
import java.util.Map;

import org.pojo.Signinpojo;
import org.utility.Baseclass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.*;
public class FbRegistration extends Baseclass {
	
	
	@Given("To launch the browser and maximize the window")
	public void to_launch_the_browser_and_maximize_the_window() {
		launchBrowser();
		WindowMaximize();

	}

	@When("To launch url of fb application")
	public void to_launch_url_of_fb_application() {
		launchUrl("https://www.facebook.com/");
		
	}

	@When("To click the create new account button")
	public void to_click_the_create_new_account_button() throws InterruptedException {
		 Signinpojo s = new Signinpojo();
		 Thread.sleep(4000);
         clickBtn(s.getCreateNewAcc());
         Thread.sleep(4000);
	}

	@When("To pass firstname in firstname text box")
	public void to_pass_firstname_in_firstname_text_box(DataTable d) throws InterruptedException {
		Thread.sleep(2000); // 1 dimensional map
		Map<String, String> m = d.asMap(String.class,String.class);
		//List<String> l = d.row(0);   // correct for one-row 4-column table
		Signinpojo s = new Signinpojo();
		passText(m.get("firstname3"), s.getFirstNameTextBoax());
		//passText(l.get(3), s.getFirstNameTextBoax());

	}

	@When("To pass secondname in secondname text box")
	public void to_pass_secondname_in_secondname_text_box() {
		  Signinpojo s = new Signinpojo(); 
          passText("salvator", s.getSecondNameTextBox());
		
	}

	@When("To pass mobileno or email in email text box")
	public void to_pass_mobileno_or_email_in_email_text_box(DataTable d) {
		List<Map<String, String>> m = d.asMaps();// 2 dimensional map
		//List<List<String>> l = d.asLists();
		Signinpojo s = new Signinpojo(); 
		passText(m.get(1).get("password1"),s.getMobileoremailTextBox() );
		//passText(l.get(1).get(2), s.getMobileoremailTextBox());

	}

	@When("To create new password using new password text box")
	public void to_create_new_password_using_new_password_text_box() {
		Signinpojo s = new Signinpojo(); 
		passText("nancy", s.getNewpasswordbox());

	}

	@Then("To close the chrome browser")
	public void to_close_the_chrome_browser() {
		//closeEntireBrowser();

	}

}
