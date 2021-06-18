package tests.employeesPage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class EmployeesPage_repository {

	public static HashMap<String, String> RandomNameGeneratorInputBox() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "randomNameContainer");
		map.put("Class", "inputBoxForAddingEmployees");
		return map;
	}
	
	public static HashMap<String, String> RandomNameGenerateButton() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "generateRandomNameButton");
		return map;
	}
	
	public static HashMap<String, String> RandomNameDeleteButton() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "deleteRandomGeneratedNameButton");
		return map;
	}
	
	public static HashMap<String, String> AddEmployeeForm() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "addCommentsForm");
		map.put("Action", "php/phpEmployees/addEmployees.php");
		return map;
	}
	
	public static HashMap<String, String> NewEmployeeNameInputBox() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "inputBoxForAddingEmployeesName");
		map.put("Class", "inputBoxForAddingEmployees");
		map.put("Placeholder", "Enter the item name");
		return map;
	}
	
	public static HashMap<String, String> NewEmployeeDepartmentDropdown() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "dropdownForAddingEmployeesDepartment");
		return map;
	}
	
	public static HashMap<String, String> NewEmployeeEmployedDateInputBox() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "inputBoxForAddingEmployeesDateEmployed");
		return map;
	}
	
	public static HashMap<String, String> NewEmployeeEndOfEmploymentDateInputBox() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "inputBoxForAddingEmployeesEndEmploymentDate");
		return map;
	}
	
	public static HashMap<String, String> NewEmployeeCommentTextBox() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "inputBoxForAddingEmployeesComment");
		return map;
	}

	public static HashMap<String, String> NewEmployeeAddEntryToDBButton() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "addEntryToEmployeesDBButton");
		return map;
	}
	
	public static HashMap<String, String> EmployeeTable() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "table");
		return map;
	}
	
	public static HashMap<String, String> DeleteEmployeeByIdInputBox() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "inputBoxForDeletingExpensesById");
		return map;
	}
	
	public static HashMap<String, String> DeleteEmployeeByIdButton() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "deleteCommentsByIdButton");
		return map;
	}
	
	public static HashMap<String, String> DeleteEmployeeTableButton() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "deleteEntireTableButton");
		return map;
	}
	
	public static HashMap<String, String> TablePagesLinkNumbers() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "nav");
		return map;
	}
	
	public static List<String> ListOfExistingDeparments() {
		return Arrays.asList("Human Resources", "Production", "Management", "Marketing", "Sanitation", "Sales", "Procurement", "Bubu");
	}

}
