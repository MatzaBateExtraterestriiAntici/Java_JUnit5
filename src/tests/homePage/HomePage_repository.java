package tests.homePage;

import java.util.HashMap; // import the HashMap class

public class HomePage_repository {

	public static HashMap<String, String> ButtonGoToGoogle() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "homePageGoToGoogleButton");
		map.put("Value", "Simply go to google");
		map.put("Tag", "input");
		return map;
	}

}