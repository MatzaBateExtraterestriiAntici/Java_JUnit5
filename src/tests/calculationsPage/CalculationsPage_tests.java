package tests.calculationsPage;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import javax.naming.NamingException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import environment.Browser;
import environment.ReadFromFile;

public class CalculationsPage_tests {
	
	/* START OF ARRAY DECLARATIONS FOR TESTING  */
	
	// Array for the IDs of the inputs
    String[] idsOfInputValues = new String[] {
    	CalculationsPage_repository.CelsiusInputBox().get("Id"),
    	CalculationsPage_repository.FahrenheitInputBox().get("Id"),
    	CalculationsPage_repository.KilogramsToPoundsInputBox().get("Id"),
    	CalculationsPage_repository.KilogramsToStonesInputBox().get("Id"),
    	CalculationsPage_repository.LitresToGallonsInputBox().get("Id"),
    	CalculationsPage_repository.LitresToPintsInputBox().get("Id"),
    	CalculationsPage_repository.MetersToFeetInputBox().get("Id"),
    	CalculationsPage_repository.MetersToInchesInputBox().get("Id"),
    };
    // Array for the values given to the inputs
	String[] valuesForInputs = new String[]{ "10", "50", "50", "23", "86.22", "100", "1.9876", "3.3333" }; 		
	// Array for the value of the convert button to use
	String[] convertButtons = new String[] {
		CalculationsPage_repository.CelsiusConvertButton().get("Value"),
		CalculationsPage_repository.FahrenheitConvertButton().get("Value"),
		CalculationsPage_repository.KilogramsToPoundsConvertButton().get("Value"),
		CalculationsPage_repository.KilogramsToStonesConvertButton().get("Value"),
		CalculationsPage_repository.LitresToGallonsConvertButton().get("Value"),
		CalculationsPage_repository.LitresToPintsConvertButton().get("Value"),
		CalculationsPage_repository.MetersToFeetConvertButton().get("Value"),
		CalculationsPage_repository.MetersToInchesConvertButton().get("Value"),
	};
	// Array for the IDs of the conversion results
	String[] idsOfConvertedResults = new String[] {
		CalculationsPage_repository.CelsiusResult().get("Id"),
		CalculationsPage_repository.FahrenheitResult().get("Id"),
		CalculationsPage_repository.KilogramsToPoundsResult().get("Id"),
		CalculationsPage_repository.KilogramsToStonesResult().get("Id"),
		CalculationsPage_repository.LitresToGallonsResult().get("Id"),
		CalculationsPage_repository.LitresToPintsResult().get("Id"),
		CalculationsPage_repository.MetersToFeetResult().get("Id"),
		CalculationsPage_repository.MetersToInchesResult().get("Id"),
	};
	// Array for the conversion result values to be verified
	String[] valuesOfResults = new String[]{ "50", "10", "110.25", "3.6220472440944884", "22.779392338177015", "211.3", "6.5213156", "131.23202099999997" };
	
	/* END OF ARRAYS FOR TESTING */
	
	
	// WebDriver element to be used
	private WebDriver _ui;
				
	// Constructor to initialize the "_ui" component with the needed browser type
	@BeforeEach
	public void BeforeEach() throws InterruptedException, NamingException
	{
		// Create a new WebDriver element of the browser type needed
		this._ui = new Browser().initialize(ReadFromFile.Read("src/Environment/WhatBrowserToUse.txt")); // "Chrome", "Edge", "Opera", "Firefox", "IE11"
	}
	
    // FIRST TEST
    // Start all of the available conversions and validate the proper values are returned by the application.
	@Test
	@Order(1)
	public void TestAllConversionsOnceAtTheSameTime() throws InterruptedException, NamingException {
		
		// Navigate to the "Calculations" page 
    	new environment.navigation.Navigation_methods(_ui).GoToTheHomePageThenToACertainPage("Calculations");
	    
	    // Verify the image of the cat
	    new CalculationsPage_methods(_ui).verifyImageOfCat();
	    
		// Traversing the array
        for (int i = 0; i < idsOfInputValues.length; i++) {
        	String inputId = (String)Array.get(idsOfInputValues, i);		// Get the proper input id value
        	String toSendvalue = (String)Array.get(valuesForInputs, i);		// Get the proper value to send
        	String convertBtn = (String)Array.get(convertButtons, i);		// Get the proper value of the convert button
        	String resultId = (String)Array.get(idsOfConvertedResults, i);	// Get the proper expected value result
        	String toVerifyValue = (String)Array.get(valuesOfResults, i);	// Get the proper text block id value
        
        	// Set a certain conversion value and verify the output result
        	new CalculationsPage_methods(_ui).setConversionValueAndVerifyOutput(inputId, toSendvalue, convertBtn, resultId, toVerifyValue);
        }
        
        // Remove all the values on the calculation page
        new CalculationsPage_methods(_ui).removeAllValuesOnTheCalculationsPage();
		
	} // END test
	
	// SECOND TEST
    // Use the select list to validate that the application properly shows the local date and the date converted to the selected time zone.
	@Test
	@Order(2)
	public void SelectSeveralCities() throws InterruptedException, NamingException {
		
		// Navigate to the "Calculations" page 
    	new environment.navigation.Navigation_methods(_ui).GoToTheHomePageThenToACertainPage("Calculations");
	    
	    CalculationsPage_repository.MapOfCitiesAndHoursDifferencies().forEach((cityName, expectedHourDifference) -> {
 	    	
	    	try {
				new CalculationsPage_methods(_ui).selectCertainCityOptionAndVerifyTheDisplayedTime(cityName, expectedHourDifference.intValue());
				new CalculationsPage_methods(_ui).removeAllValuesOnTheCalculationsPage();
    		} catch (InterruptedException e) {
    			Assertions.fail(e.getStackTrace().toString());
			} catch (NamingException e) {
				Assertions.fail(e.getStackTrace().toString());
			}
	    
	    }); // END FOR each loop

	} // END test
	
	// THIRD TEST
    // Start each of the available conversions with several different value and validate the proper values are returned by the application.
	@Test
	@Order(3)
	public void TestAllConversionsWithSeveralValues() throws InterruptedException, NamingException {
		
		// Navigate to the "Calculations" page 
    	new environment.navigation.Navigation_methods(_ui).GoToTheHomePageThenToACertainPage("Calculations");
	    
	    // Verify the image of the cat
    	new CalculationsPage_methods(_ui).verifyImageOfCat();
	    
		// Traversing the array
        for (int i = 0; i < idsOfInputValues.length; i++) {
        	String inputId = (String)Array.get(idsOfInputValues, i); 		// Get the proper input id value
        	String convertBtn = (String)Array.get(convertButtons, i);		// Get the proper value of the convert button
        	String resultId = (String)Array.get(idsOfConvertedResults, i);	// Get the proper text block id value
        	
        	for (double ii = 0; ii < Math.random() * (300 - 100) + 100; ii+= 23.23){
        		String toSendvalue = String.valueOf(ii); 	// Get the proper to convert value
        		String toVerifyValue = "";					// Declare the expected result value as empty
        		// Depending on what entry is currently used, calculate the expected result value
        		switch(i) {
        		  case 0:
        			toVerifyValue = conversionCalculation((double)(ii * 9 / 5 + 32));
        		    break;
        		  case 1:
         			toVerifyValue = conversionCalculation((double)(0.5555555555555556 * (ii-32)));
        		    break;
        		  case 2:
        			toVerifyValue = conversionCalculation((double)(ii * 2.205));
          		    break;
        		  case 3:
        			toVerifyValue = conversionCalculation((double)(ii / 6.35));
          		    break;
        		  case 4:
        			toVerifyValue = conversionCalculation((double)(ii / 3.785));
          		    break;
        		  case 5:
        			toVerifyValue = conversionCalculation((double)(ii * 2.113));
          		    break;
        		  case 6:
        			toVerifyValue = conversionCalculation((double)(ii * 3.281));
          		    break;
        		  case 7:
        			toVerifyValue = conversionCalculation((double)(ii * 39.37));
          		    break;
        		}
        		
        		// Set a certain conversion value and verify the output result
        		new CalculationsPage_methods(_ui).setConversionValueAndVerifyOutput(inputId, toSendvalue, convertBtn, resultId, toVerifyValue);
        		// Remove all the values on the calculation page
        		new CalculationsPage_methods(_ui).removeAllValuesOnTheCalculationsPage();
        	}
        }       
		
	} // END test
	
	@AfterEach
	public void EndOfAllTests() {
		
		// Close the browser instance
	    _ui.close();
	
	} // END test
	
	/* START OF LOCAL FUNCTIONS FOR TESTING  */
	
	// Function used to properly format the expected conversion calculation result
	private String conversionCalculation(double d) {
		// Ensure that the symbol '.' is used (and not any other like ',')
		DecimalFormatSymbols decimalSeparator = new DecimalFormatSymbols(Locale.US);
		// Ensure that the maximum number of decimals used is 15
		DecimalFormat decimalFormat = new DecimalFormat("#.###############", decimalSeparator);
		// Return the formatted value
		return decimalFormat.format(d); 
	} // END function
	
	/* END OF LOCAL FUNCTIONS FOR TESTING  */

} // END class