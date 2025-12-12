package org.stepdefinition;


import org.utility.Baseclass;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class HooksClass extends Baseclass{
	
	//precondition
	@Before(order = 1)
	private void Precondition2() {
		launchBrowser();
		System.out.println("launch the browser");
	}
	@Before(order = 2)
	private void Precondition1() {
		WindowMaximize();
		System.out.println("max the window");
	}
	@Before(order = 3 , value = "@Smoke")
	private void Precondition3() {
		System.out.println("precondition 3");
	}
	
	//postcondition
	@After(order = 10 , value = "@Smoke")
	private void Postcondition2() {
		System.out.println("Take screenshot of scenarios");
	}
	//postcondition
		@After(order = 4)
		private void Postcondition1() {
			closeEntireBrowser();
			System.out.println("close entire browser");

		}
	
	
	
	
	
	
	
	

}
