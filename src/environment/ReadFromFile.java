package environment;

import java.io.File;  // Import the File class
import java.io.FileNotFoundException;  // Import this class to handle errors
import java.util.Scanner; // Import the Scanner class to read text files

public class ReadFromFile {
	
	/**
	 * Simply read from a certain file and return the string value found.
	 * @param filePathAndName /// "WhatBrowserToUse.txt"
	 * @return String value what was found.
	 */
	public static String Read(String filePathAndName) {
	    String data = null;
		try {
	    	File f = new File(filePathAndName);
	    	System.out.println(f.getAbsolutePath());
	    	Scanner scn = new Scanner(f);
	    	data = scn.nextLine();
	    	scn.close();
	    	return data;
	    } 
	    catch (FileNotFoundException e) {
	    	System.out.println("An error occurred.");
	    	e.printStackTrace();
	    }
		return null;
	}
}
