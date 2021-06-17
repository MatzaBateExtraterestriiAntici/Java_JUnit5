package customfeatures;

import org.junit.Assert;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebElement;

public class CustomAssertions {

	public static boolean customAssertObjectsAreEqual(Object first, Object second) {
		try {
			// Verify that the two Object elements provided are equal
			Assertions.assertEquals(first, second);
		}
		catch (Exception e) {
			// Fail the test with the exception message
    	    Assert.fail(e.getMessage());
    	    // Return the value false because an exception occurred
    	    return false;
		}
		// Return the value true if the assert was successful
		return true;
	}
	
	public static boolean customAssertObjectExistsOrNot(Boolean bool, WebElement o) {
		try {
			// Verify that the element is or not displayed and enabled
			Assertions.assertEquals(bool, o.isDisplayed());
			Assertions.assertEquals(bool, o.isEnabled());
		}
		catch (Exception e) {
			// Fail the test with the exception message
    	    Assert.fail(e.getMessage());
    	    // Return the value false because an exception occurred
    	    return false;
		}
		// Return the value true if the assert was successful
		return true;
	}
	
	public static boolean customAssertObjectHasCertainPropertyValue(WebElement o, String propertyName, String propertyValue) {
		try {
			// Verify that the two Object elements provided are equal
			Assertions.assertEquals(o.getAttribute(propertyName), propertyValue);
		}
		catch (Exception e) {
			// Fail the test with the exception message
    	    Assert.fail(e.getMessage());
    	    // Return the value false because an exception occurred
    	    return false;
		}
		// Return the value true if the assert was successful
		return true;
	}
	
}
