package tests.expensesPage;

import java.util.Arrays;
import java.util.List;

import javax.naming.NamingException;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import customfeatures.ElementActions;
import customfeatures.Pause;

public class ExpensesPage_methods {

	// WebDriver element.
	private WebDriver _ui;
			
	/**
	  * Constructor to assign the WebDriver element value.
	  * @param _ui WebDriver instance to be used.
	  */
	public ExpensesPage_methods(WebDriver _ui)
	{
		this._ui = _ui;
	}
	
	public void VerifyTheExpensesPageControlsAreDisplayed() throws InterruptedException, NamingException {

		// Create a list with all the element IDs
		List<String> elementIds = Arrays.asList(ExpensesPage_repository.ExpensesTable().get("Id")
												,ExpensesPage_repository.DeleteEntireTableButton().get("Id")
												,ExpensesPage_repository.DeleteExpenseByIdButton().get("Id")
												,ExpensesPage_repository.NewExpenseAddToDBButton().get("Id"));
		
		// Perform a certain action for each element of the list
		elementIds.forEach(id -> {
			try {
				// Wait until the  element is properly displayed
				new Pause(_ui).untilElementPresent(id);
			} 
			catch (Exception e) {
				Assertions.fail(e.getStackTrace().toString());
			}
		});
		
	}
	
	public void AddAnExpenseEntry(String expenseName, String expenseCost, String expenseMaker, int randomNo, String loremString) throws InterruptedException, NamingException {
		
		// Get the form as a web element
		WebElement addExpenseForm = _ui.findElement(By.id(ExpensesPage_repository.AddExpenseForm().get("Id")));
		// Validate the the form is displayed and has the proper action value
		Assertions.assertTrue(addExpenseForm.isDisplayed());
		Assertions.assertEquals(ExpensesPage_repository.AddExpenseForm().get("Action"), addExpenseForm.getAttribute("Action"));
		
		// Get the Expense item name input as a web element
		WebElement addExpenseNameInput = _ui.findElement(By.id(ExpensesPage_repository.NewExpenseItemNameInputBox().get("Id")));
		// Focus (move the mouse over the) Expense item name input
		new ElementActions(_ui).customScrollTo(addExpenseNameInput);
	    // Write the needed value inside the Expense item name input
		addExpenseNameInput.sendKeys(expenseName);
		// Simple remove focus from the element
		new ElementActions(_ui).removeFocusFromACertainElement(addExpenseNameInput);
		// Verify that the text of the eExpense item name input is the expected one
		customfeatures.CustomAssertions.customAssertObjectsAreEqual(expenseName, addExpenseNameInput.getAttribute("value"));
		
		// Get the Expense cost input as a web element
		WebElement addExpenseCostInput = _ui.findElement(By.id(ExpensesPage_repository.NewExpenseCostInputBox().get("Id")));
		// Focus (move the mouse over the) Expense cost input
		new ElementActions(_ui).customScrollTo(addExpenseCostInput);
		// Write the needed value inside the Expense item name input
		addExpenseCostInput.sendKeys(expenseCost);
		// Simple remove focus from the element
		new ElementActions(_ui).removeFocusFromACertainElement(addExpenseCostInput);
		// Verify that the text of the Expense cost input is the expected one
		customfeatures.CustomAssertions.customAssertObjectsAreEqual(expenseCost, addExpenseCostInput.getAttribute("value"));

		// Get the Expense Creator name input as a web element
		WebElement addExpenseMakerInput = _ui.findElement(By.id(ExpensesPage_repository.NewExpenseWhoEnteredInputBox().get("Id")));
		// Focus (move the mouse over the) Expense Creator name
		new ElementActions(_ui).customScrollTo(addExpenseMakerInput);
		// Write the needed value inside the Expense Creator name input
		addExpenseMakerInput.sendKeys(expenseMaker);
		// Simple remove focus from the element
		new ElementActions(_ui).removeFocusFromACertainElement(addExpenseMakerInput);
		// Verify that the text of the Expense Creator name input is the expected one
		customfeatures.CustomAssertions.customAssertObjectsAreEqual(expenseMaker, addExpenseMakerInput.getAttribute("value"));
				
		// Only execute this code if the number is strictly smaller than 5
		if (randomNo < 5) {
			// Get the Comment input as a web element
			WebElement addExpensesCommentInput = _ui.findElement(By.id(ExpensesPage_repository.NewExpenseCommentInputBox().get("Id")));
			// Focus (move the mouse over the) comment input box
			new ElementActions(_ui).customScrollTo(addExpensesCommentInput);
			// Write the needed value inside the comment input
			addExpensesCommentInput.sendKeys(loremString);
			// Simple remove focus from the element
			new ElementActions(_ui).removeFocusFromACertainElement(addExpensesCommentInput);
			// Verify that the text of the comment input is the expected one
			customfeatures.CustomAssertions.customAssertObjectsAreEqual(loremString, addExpensesCommentInput.getAttribute("value"));
		}
		
		// Simple click action on the Add Expenses to the Database button
		new ElementActions(_ui).customClick(ExpensesPage_repository.NewExpenseAddToDBButton().get("Id"));
		// Wait until the Expenses Page controls are displayed
		VerifyTheExpensesPageControlsAreDisplayed();
	}
		
}
