package environment.navigation;

import java.util.HashMap; // import the HashMap class

public class Navigation_repository {

	public static HashMap<String, String> NavigationBar() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "navigationMenu");
		map.put("Class", "scrollmenu");
		return map;
	}
	
	public static HashMap<String, String> NavigationBarDropdownButton() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "navigationMenuDatabasesDropdown");
		map.put("Class", "dropdown");
		return map;
	}
	
	public static HashMap<String, String> HeaderImage() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "headerImage");
		map.put("Class", "header-img");
		return map;
		
	}
	
	public static HashMap<String, String> IdOfNavigationButtons() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("./", "empty");
		map.put("Home", "home");
		map.put("Lists", "lists");
		map.put("Modals", "modals");
		map.put("Calculations", "calculations");
		map.put("Comments", "comments");
		map.put("Expenses", "expenses");
		map.put("Employees", "employees");
		map.put("Contact", "contact");
		map.put("Maps", "maps");
		map.put("About", "about");
		map.put("Travel", "travel");
		return map;
	}
}
