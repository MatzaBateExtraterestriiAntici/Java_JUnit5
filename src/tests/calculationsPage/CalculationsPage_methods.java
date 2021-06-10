package tests.calculationsPage;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import customfeatures.ElementActions;
import customfeatures.Pause;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.naming.NamingException;

public class CalculationsPage_methods {

	// WebDriver element.
	private WebDriver _ui;
		
	/**
	 * Constructor to assign the WebDriver element value.
	 * @param _ui WebDriver instance to be used.
	 */
	 public CalculationsPage_methods(WebDriver _ui)
	 {
		 this._ui = _ui;
	 }
		
	public void selectCertainCityOptionAndVerifyTheDisplayedTime(String cityName, int expectedHourDifference) throws InterruptedException, NamingException {

		// Get the element for the list of cities title
		WebElement title = _ui.findElement(By.id(CalculationsPage_repository.TitleForListsOfCities().get("Id")));
		
		// Simple click action on the element
		new ElementActions(_ui).customClick(title);
		
		// Verify that the text of the element is the expected one from the repository
		Assertions.assertEquals(title.getText(), CalculationsPage_repository.TitleForListsOfCities().get("Text"));
		
		// Wait until the Select list element is properly displayed
		new Pause(_ui).untilElementPresent(CalculationsPage_repository.ListOfCities().get("Id"));
				
		// Get the element for the cities select list 
		WebElement selectList = _ui.findElement(By.id(CalculationsPage_repository.ListOfCities().get("Id")));  
		// Create a new select element from the list element above
		Select sel = new Select(selectList);  
		
		// Focus (move the mouse over the) select list element
		new ElementActions(_ui).customScrollTo(selectList);
		
		// Ensure that the proper element is selected
		//sel.selectByValue(cityName);
		sel.selectByVisibleText(cityName);  
		
		// Get the element for the daylight savings checkbox 
		WebElement chk = _ui.findElement(By.id(CalculationsPage_repository.DaylightSavingsCheckbox().get("Id")));
		
		// Simple click action on the checkbox
		new ElementActions(_ui).customClick(chk);
		
		// Get the current time and the time in the needed city
	  	Date dateNow = Calendar.getInstance().getTime();  
	  	DateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");  
	  	String dateHere = dateFormat.format(dateNow);  
	  	
	  	Calendar cal = Calendar.getInstance(); 							// creates calendar
	  	cal.setTime(dateNow);               							// sets calendar time/date
	  	cal.add(Calendar.HOUR_OF_DAY, expectedHourDifference);      	// adds one hour
	  	String formattedDateInCity = dateFormat.format(cal.getTime());
	  	
	  	// Verify that the checkbox element is properly selected
	 	Assertions.assertTrue(chk.isSelected());
	 		
	 	//try {
	 	//	TimeUnit.MILLISECONDS.sleep(200);
	 	//} catch (InterruptedException e) {
	 	//	e.printStackTrace();
	 	//}
	 	
	 	// Wait until the Time in different cities <div> element is properly displayed
	 	new Pause(_ui).untilElementPresent(CalculationsPage_repository.TimeInDifferentCitiesDiv().get("Id"));
		
		// Validate that the current and in the needed city times are properly displayed
		WebElement timeInCitiesTextContainer = _ui.findElement(By.id(CalculationsPage_repository.TimeInDifferentCitiesDiv().get("Id"))).findElement(By.tagName("a"));
		WebElement timeHereText = _ui.findElement(By.id(CalculationsPage_repository.TimeInDifferentCitiesDiv().get("Id"))).findElement(By.cssSelector("a:nth-child(1)"));
		WebElement timeInChosenCityText = _ui.findElement(By.id(CalculationsPage_repository.TimeInDifferentCitiesDiv().get("Id"))).findElement(By.cssSelector("a:nth-child(2)"));

		Assertions.assertTrue(timeInCitiesTextContainer.isDisplayed());
		Assertions.assertTrue(timeHereText.isDisplayed());
		Assertions.assertTrue(timeInChosenCityText.isDisplayed());
		
		String lastTwoDigits = timeHereText.getText().substring(timeHereText.getText().length()-2, timeHereText.getText().length());
		dateHere = dateHere.substring(0, dateHere.length()-2) + lastTwoDigits;
		
		// Verify that the text of the element is the expected one from the repository
		customfeatures.CustomAssertions.customAssertObjectsAreEqual(timeHereText.getText(), "Local Time is " + dateHere);
		
		// Verify that the text of the element is the expected one from the repository
		customfeatures.CustomAssertions.customAssertObjectsAreEqual(timeInChosenCityText.getText(), "The time in " + cityName + " is currently " + formattedDateInCity);

	}
	
	public void removeAllValuesOnTheCalculationsPage() throws InterruptedException, NamingException {
		// Get the element for the list of cities title
		WebElement clearAllBtn = _ui.findElement(By.id(CalculationsPage_repository.ClearAllCalculationFieldsButton().get("Id")));
		
		// Simple click action on the checkbox
		new ElementActions(_ui).customClick(clearAllBtn);
	}
	
	public void verifyImageOfCat() throws InterruptedException, NamingException {
		// Get the element for the list of cities title
		WebElement image = _ui.findElement(By.className(CalculationsPage_repository.ImageOfCat().get("Class")));
		
		// Simple scroll to the image
		new ElementActions(_ui).customScrollTo(image);
		
		// Assert that the image exists and is displayed and the proper property is available (path)
		customfeatures.CustomAssertions.customAssertObjectExistsOrNot(true, image);
		customfeatures.CustomAssertions.customAssertObjectHasCertainPropertyValue(image, "src", CalculationsPage_repository.ImageOfCat().get("SRC"));	
	}
	
	public void setConversionValueAndVerifyOutput(String inputId, String sentValue, String convertBtnValue, String resultId, String expectedValue) throws InterruptedException, NamingException {
		// Get the element for the input of the value to be converted
		WebElement input = _ui.findElement(By.id(inputId));
		
		// Simple scroll to the input
		new ElementActions(_ui).customScrollTo(input);
		
		// Write the needed value inside the input box
		input.sendKeys(sentValue);
		
		// Get the element for the convert button needed
		WebElement convertBtn = _ui.findElement(By.cssSelector("input[value=\"" + convertBtnValue + "\"]"));
		
		// Simple click action on the needed convert button
		new ElementActions(_ui).customClick(convertBtn);
		
		// Get the element for the result value
		WebElement result = _ui.findElement(By.id(resultId));
		
		// Assert that the image result value element is properly displayed
		customfeatures.CustomAssertions.customAssertObjectExistsOrNot(true, result);
		
		// Verify that the input has the proper value
		customfeatures.CustomAssertions.customAssertObjectsAreEqual(input.getAttribute("value"), sentValue);
		
		// Verify that the text of the result is the expected value (properly converted)
		customfeatures.CustomAssertions.customAssertObjectsAreEqual(result.getText(), expectedValue);

	}
	
}