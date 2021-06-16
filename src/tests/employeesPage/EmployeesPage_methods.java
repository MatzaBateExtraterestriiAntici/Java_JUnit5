package tests.employeesPage;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import customfeatures.CustomAssertions;
import customfeatures.DateEditing;
import customfeatures.ElementActions;
import customfeatures.Pause;
import customfeatures.PromptActions;

import java.util.*;

import javax.naming.NamingException;

public class EmployeesPage_methods {

	// WebDriver element.
	private WebDriver _ui;
			
	/**
	  * Constructor to assign the WebDriver element value.
	  * @param _ui WebDriver instance to be used.
	  */
	public EmployeesPage_methods(WebDriver _ui)
	{
		this._ui = _ui;
	}
	
	public void VerifyTheEmployeePageControlsAreDisplayed() throws InterruptedException, NamingException {

		// Wait until the table element is properly displayed
		new Pause(_ui).untilElementPresent(EmployeesPage_repository.EmployeeTable().get("Id"));
		// Wait until the table element is properly displayed
		new Pause(_ui).untilElementPresent(EmployeesPage_repository.RandomNameGeneratorInputBox().get("Id"));
		// Wait until the table element is properly displayed
		new Pause(_ui).untilElementPresent(EmployeesPage_repository.RandomNameGenerateButton().get("Id"));
		// Wait until the table element is properly displayed
		new Pause(_ui).untilElementPresent(EmployeesPage_repository.DeleteEmployeeByIdInputBox().get("Id"));
		// Wait until the table element is properly displayed
		new Pause(_ui).untilElementPresent(EmployeesPage_repository.DeleteEmployeeByIdButton().get("Id"));
		// Wait until the table element is properly displayed
		new Pause(_ui).untilElementPresent(EmployeesPage_repository.DeleteEmployeeTableButton().get("Id"));
		
	}
	
	public String GenerateARandomNameAndReturnIt() throws InterruptedException, NamingException {
		
		// Get the random name button as a web element
		WebElement generateRandomNameButton = _ui.findElement(By.id(EmployeesPage_repository.RandomNameGenerateButton().get("Id")));
		// Focus (move the mouse over the) generate random name button
		new ElementActions(_ui).customScrollTo(generateRandomNameButton);
		// Simple click action on the generate random name button
		new ElementActions(_ui).customClick(generateRandomNameButton);
		// Get the random name input as a web element
		WebElement randomName = _ui.findElement(By.id(EmployeesPage_repository.RandomNameGeneratorInputBox().get("Id")));
		// Focus (move the mouse over the) select list element
		new ElementActions(_ui).customScrollTo(randomName);
		// Validate the the input is displayed
		Assertions.assertTrue(randomName.isDisplayed());
		// Get the text value of the input (the name value generated)
		String name = randomName.getText();
		// Validate that the name value is not empty
		Assertions.assertNotEquals(name, "");
		// Return the name value generated
		return name;
		
	}
	
	public void AddAnEmployeeEntry(String name, String department, Date dateStart, Date dateEnd, int randomNo, String loremString) throws InterruptedException, NamingException {
		
		// Get the random name input as a web element
		WebElement addEmployeeForm = _ui.findElement(By.id(EmployeesPage_repository.AddEmployeeForm().get("Id")));
		// Validate the the form is displayed and has the proper action value
		Assertions.assertTrue(addEmployeeForm.isDisplayed());
		Assertions.assertEquals(EmployeesPage_repository.AddEmployeeForm().get("Action"), addEmployeeForm.getAttribute("Action"));
		
		// Get the New Employee name input as a web element
		WebElement addEmployeeNameInput = _ui.findElement(By.id(EmployeesPage_repository.NewEmployeeNameInputBox().get("Id")));
		// Focus (move the mouse over the) generate random name button
		new ElementActions(_ui).customScrollTo(addEmployeeNameInput);
	    // Write the needed value inside the employee name input
		addEmployeeNameInput.sendKeys(name);
		// Simple remove focus from the element
		new ElementActions(_ui).removeFocusFromACertainElement(addEmployeeNameInput);
		// Verify that the text of the employee name input is the expected one
		customfeatures.CustomAssertions.customAssertObjectsAreEqual(name, addEmployeeNameInput.getAttribute("value"));
		
		// Get the New Employee name input as a web element
		WebElement departmentSelect = _ui.findElement(By.id(EmployeesPage_repository.NewEmployeeDepartmentDropdown().get("Id")));
		// Create a new select element from the list element above
		Select dep = new Select(departmentSelect);  
		// Focus (move the mouse over the) select list element
		new ElementActions(_ui).customScrollTo(departmentSelect);
		// Ensure that the proper element is selected
		dep.selectByVisibleText(department);
		// Simple remove focus from the element
		new ElementActions(_ui).removeFocusFromACertainElement(departmentSelect);
		// Verify that the text of the employee name input is the expected one
		customfeatures.CustomAssertions.customAssertObjectsAreEqual(department, departmentSelect.getAttribute("value"));

		// Get the New Employee name input as a web element
		WebElement addEmployeeStartDateInput = _ui.findElement(By.id(EmployeesPage_repository.NewEmployeeEmployedDateInputBox().get("Id")));
		// Focus (move the mouse over the) generate random name button
		new ElementActions(_ui).customScrollTo(addEmployeeStartDateInput);
		// Write the needed value inside the employee name input
		addEmployeeStartDateInput.sendKeys(DateEditing.ReturnFormattedStringFromDate(dateStart, "MM/dd/yyyy"));
		// Simple remove focus from the element
		new ElementActions(_ui).removeFocusFromACertainElement(addEmployeeStartDateInput);
		// Verify that the text of the employee name input is the expected one
		customfeatures.CustomAssertions.customAssertObjectsAreEqual(DateEditing.ReturnFormattedStringFromDate(dateStart, "yyyy-MM-dd"), addEmployeeStartDateInput.getAttribute("value"));
				
		
		// Get the New Employee name input as a web element
		WebElement addEmployeeEndDateInput = _ui.findElement(By.id(EmployeesPage_repository.NewEmployeeEndOfEmploymentDateInputBox().get("Id")));
		// Focus (move the mouse over the) generate random name button
		new ElementActions(_ui).customScrollTo(addEmployeeEndDateInput);
		// Write the needed value inside the employee name input
		addEmployeeEndDateInput.sendKeys(DateEditing.ReturnFormattedStringFromDate(dateEnd, "MM/dd/yyyy"));
		// Simple remove focus from the element
		new ElementActions(_ui).removeFocusFromACertainElement(addEmployeeEndDateInput);
		// Verify that the text of the employee name input is the expected one
		customfeatures.CustomAssertions.customAssertObjectsAreEqual(DateEditing.ReturnFormattedStringFromDate(dateEnd, "yyyy-MM-dd"), addEmployeeEndDateInput.getAttribute("value"));
		
		// Only execute this code if the number is strictly smaller than 5
		if (randomNo < 5) {
			// Get the New Employee name input as a web element
			WebElement addEmployeeCommentInput = _ui.findElement(By.id(EmployeesPage_repository.NewEmployeeCommentTextBox().get("Id")));
			// Focus (move the mouse over the) generate random name button
			new ElementActions(_ui).customScrollTo(addEmployeeCommentInput);
			// Write the needed value inside the employee name input
			addEmployeeCommentInput.sendKeys(loremString);
			// Simple remove focus from the element
			new ElementActions(_ui).removeFocusFromACertainElement(addEmployeeCommentInput);
			// Verify that the text of the employee name input is the expected one
			customfeatures.CustomAssertions.customAssertObjectsAreEqual(loremString, addEmployeeCommentInput.getAttribute("value"));
		}
		
		// Simple click action on the Add User to the Database button
		new ElementActions(_ui).customClick(EmployeesPage_repository.NewEmployeeAddEntryToDBButton().get("Id"));
		// Wait until the Employee Page controls are displayed
		VerifyTheEmployeePageControlsAreDisplayed();
	}
	
	public void VerifyTheEmployeeEntryIsAddedProperly(String name, String department, Date dateStart, Date dateEnd, int randomNo, String loremString) throws InterruptedException, NamingException {
		
		// Wait until the Employee Page controls are displayed
		VerifyTheEmployeePageControlsAreDisplayed();
		
		WebElement tablePageControl = _ui.findElement(By.id(EmployeesPage_repository.TablePagesLinkNumbers().get("Id"))); 
		new ElementActions(_ui).customScrollTo(tablePageControl);
		
		// Focus (move the mouse over the) generate random name button
		List<WebElement> tablePages = tablePageControl.findElements(By.tagName("a"));
		//Assertions.assertEquals(1, tablePages.size());
		new ElementActions(_ui).customClick(tablePages.get(tablePages.size() - 1));
		
		VerifyTheEmployeePageControlsAreDisplayed();

		List<WebElement> tableBodyRows = _ui.findElement(By.id(EmployeesPage_repository.EmployeeTable().get("Id"))).findElement(By.tagName("tbody")).findElements(By.tagName("tr"));
		WebElement lastRow = tableBodyRows.get(tableBodyRows.size() - 1);
	
		Assertions.assertTrue(lastRow.isDisplayed());

		//Assertions.assertEquals(lastRow.findElements(By.tagName("td")).size(), 1);
		Assertions.assertEquals(lastRow.findElements(By.tagName("td")).get(1).getText(), name);
		Assertions.assertEquals(lastRow.findElements(By.tagName("td")).get(2).getText(), department);
		Assertions.assertEquals(lastRow.findElements(By.tagName("td")).get(3).getText(), DateEditing.ReturnFormattedStringFromDate(dateStart, "yyyy-MM-dd"));
		Assertions.assertEquals(lastRow.findElements(By.tagName("td")).get(4).getText(), DateEditing.ReturnFormattedStringFromDate(dateEnd, "yyyy-MM-dd"));
		// Only execute this code if the number is strictly smaller than 5
		if (randomNo < 5) {
			// Validate that the Comment cell has received the proper value
			Assertions.assertEquals(lastRow.findElements(By.tagName("td")).get(5).getText(), loremString);
		} // ELSE execute this code
		else { 
			// Validate that the Comment cell has received the proper value
			Assertions.assertEquals(lastRow.findElements(By.tagName("td")).get(5).getText(), "");
		}
		
	}
	
	public void DeleteTheEntireEmployeeDatabase() throws InterruptedException, NamingException {
		
		// Wait until the Employee Page controls are displayed
		VerifyTheEmployeePageControlsAreDisplayed();
		
		WebElement deleteEmployeeTableButton = _ui.findElement(By.id(EmployeesPage_repository.DeleteEmployeeTableButton().get("Id"))); 
		new ElementActions(_ui).customScrollTo(deleteEmployeeTableButton);
		// Simply click on the delete employee button
		new ElementActions(_ui).customClick(EmployeesPage_repository.DeleteEmployeeTableButton().get("Id"));
		
		// Verify that the proper text is displayed on the prompt
		CustomAssertions.customAssertObjectsAreEqual("Are you sure you want to delete the entire DB content ? (this action cannot be undone...)", new PromptActions(_ui).getTextFromPrompt());
		
		// Accept the prompt
		new PromptActions(_ui).acceptPrompt();

		WebElement tablePageControl = _ui.findElement(By.id(EmployeesPage_repository.TablePagesLinkNumbers().get("Id"))); 
		new ElementActions(_ui).customScrollTo(tablePageControl);
		
		// Focus (move the mouse over the) generate random name button
		List<WebElement> tablePages = tablePageControl.findElements(By.tagName("a"));
		Assertions.assertEquals(0, tablePages.size());
		
		// Get the list of displayed rows
		List<WebElement> tableRows = _ui.findElement(By.id(EmployeesPage_repository.EmployeeTable().get("Id"))).findElement(By.tagName("tbody")).findElements(By.tagName("tr"));
		// Ensure that only one row is displayed (header)
		Assertions.assertEquals(1, tableRows.size());

		// Wait until the Employee Page controls are displayed
		VerifyTheEmployeePageControlsAreDisplayed();
		
	}
	
}
