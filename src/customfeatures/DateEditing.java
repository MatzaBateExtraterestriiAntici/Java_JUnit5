package customfeatures;

import java.util.*;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import org.junit.Assert;

public class DateEditing {

	public static String ReturnFormattedStringFromDate(Date date, String df) {
		try {
			DateFormat dateFormat = new SimpleDateFormat(df);
		  	return dateFormat.format(date);
		}
		catch (Exception e) {
			// Fail the test with the exception message
    	    Assert.fail(e.getStackTrace().toString());
    	    // Return the value null because an exception occurred
    	    return null;
		}
	}
	
	public static Date ReturnDateFromThePast(Date date, int yearsDif, int daysDif, int hoursDif) {
		try {
			Calendar calendar = Calendar.getInstance(); 				// Create the calendar element
			calendar.setTime(date);            							// Sets the calendar time/date
		  	if (yearsDif != 0) {
		  		calendar.add(Calendar.YEAR, -yearsDif);      			// Subtract the needed years amount
		  	}
		  	if (daysDif != 0) {
		  		calendar.add(Calendar.DAY_OF_MONTH, -daysDif);      	// Subtract the needed days amount
		  	}
		  	if (hoursDif != 0) {
		  		calendar.add(Calendar.HOUR_OF_DAY, -hoursDif);      	// Subtract the needed hours amount
		  	}
		  	return calendar.getTime();
		}
		catch (Exception e) {
			// Fail the test with the exception message
    	    Assert.fail(e.getStackTrace().toString());
    	    // Return the value null because an exception occurred
    	    return null;
		}
	}
	
}
