package environment.navigation;

import javax.naming.NamingException;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import customfeatures.ElementActions;
import customfeatures.Pause;
import tests.homePage.HomePage_repository;

public class Navigation_methods {
	
	// WebDriver element.
	private WebDriver _ui;
	
	/**
	 * Constructor to assign the WebDriver element value.
	 * @param _ui WebDriver instance to be used.
	 */
	public Navigation_methods(WebDriver _ui)
    {
        this._ui = _ui;
    }

	/**
	 * Method to navigate to the home page of the site.
	 * @throws NamingException 
	 * @throws InterruptedException 
	 */
	public void GoToTheHomePage() throws InterruptedException, NamingException {
		// Go to the HOME page of the application
		_ui.get("http://daguno.rf.gd/index.html");

		// Wait until the hope page is displayed and the "GoToGoogle" button is present
		new Pause(_ui).untilElementPresent(HomePage_repository.ButtonGoToGoogle().get("Id"));
				
		// Get the web element for the "GoToGoogle" button 
		WebElement homePageDistinctButton = _ui.findElement(By.id(HomePage_repository.ButtonGoToGoogle().get("Id")));
		
		// Verify that the button is properly displayed
		Assertions.assertTrue(homePageDistinctButton.isDisplayed());
	}
	
	/**
	 * Method to navigate to a certain page of the site.
	 * @param driver
	 * @param pageName = "./", "Home", "Lists", "Modals", "Calculations", "Comments", "Expenses", "Employees", "Contact", "Maps", "About", "Travel"
	 * @throws NamingException 
	 * @throws InterruptedException 
	 */
	public void GoToACertainPage(String pageName) throws InterruptedException, NamingException {
		
		// Wait until the hope page is displayed and the "GoToGoogle" button is present
		new Pause(_ui).untilElementPresent(Navigation_repository.NavigationBar().get("Id"));
		
		if (pageName == "Comments" || pageName == "Employees" || pageName == "Expenses") {			
			// Simple click action on the dropdown navigation button
			new ElementActions(_ui).customClick(Navigation_repository.NavigationBarDropdownButton().get("Id"));
		}
		
		// Simple click action on the button for the needed page
		new ElementActions(_ui).customClick(Navigation_repository.IdOfNavigationButtons().get(pageName));
		
		// Wait until the hope page is displayed and the "GoToGoogle" button is present
		new Pause(_ui).untilElementPresent(Navigation_repository.HeaderImage().get("Id"));
	}
	
	/**
	 * Method to navigate to a certain page of the site WITH skipping 
	 * @param driver
	 * @param pageName = "./", "Home", "Lists", "Modals", "Calculations", "Comments", "Expenses", "Employees", "Contact", "Maps", "About", "Travel"
	 * @throws NamingException 
	 * @throws InterruptedException 
	 */
	public void GoToTheHomePageThenToACertainPage(String pageName) throws InterruptedException, NamingException {
		// Go to the HOME page of the application
		GoToTheHomePage();
		// Go to a certain page of the application
		GoToACertainPage(pageName);
	}

	//TimeUnit.SECONDS.sleep(3);
}
