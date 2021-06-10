package environment.navigation;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

import javax.naming.NamingException;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import environment.Browser;
import environment.ReadFromFile;

public class Navigation_tests {

	// WebDriver element to be used
	private WebDriver _ui;
	
	// Constructor to initialize the "_ui" component with the needed browser type
	private Navigation_tests() throws InterruptedException, NamingException
    {
        this._ui = new Browser().initialize(ReadFromFile.Read("src/Environment/WhatBrowserToUse.txt")); // "Chrome", "Edge", "Opera", "Firefox", "IE11"
    }
	
	// FIRST TEST
    // Go to all of the pages of the site and verify that the page is properly loaded.
	@Test
	@Order(1)
	public void NavigateToAllThePagesOfTheSite() throws InterruptedException, NamingException {
		
		// Navigate to the "Home" page 
    	new Navigation_methods(_ui).GoToTheHomePage();
    	
    	// Get the pages HashMap 
    	HashMap<String, String> hm = Navigation_repository.IdOfNavigationButtons();
    	
    	// Getting an iterator
        Iterator<Entry<String, String>> hmIterator = hm.entrySet().iterator();
  
        // Ensure that the iterator skips over the first entry
        hmIterator.next();
        
        // Iterate through the HashMap 
        while (hmIterator.hasNext()) {
            new Navigation_methods(_ui).GoToACertainPage(hmIterator.next().getKey().toString());
        }; // END WHILE loop
		
	} // END test
	
	@AfterEach
	public void EndOfEachTest() {
		// Close the browser instance
	    _ui.close();
	} // END test
	
}