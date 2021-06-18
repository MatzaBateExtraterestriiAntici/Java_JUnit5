package tests.expensesPage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ExpensesPage_repository {

	public static HashMap<String, String> TotalValueInputBox() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "inputBoxForDisplayingTotalValue");
		map.put("Class", "addUpdateDeleteInputBox");
		map.put("Name", "showTotalAmount");
		map.put("Placeholder", "What is the total amount spent?");
		return map;
	}
	
	public static HashMap<String, String> AddExpenseForm() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "addCommentsForm");
		map.put("Action", "php/phpExpenses/addExpenses.php");
		return map;
	}
	
	public static HashMap<String, String> NewExpenseItemNameInputBox() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "inputBoxForAddingExpensesItemName");
		return map;
	}
	
	public static HashMap<String, String> NewExpenseCostInputBox() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "inputBoxForAddingExpensesCost");
		return map;
	}
	
	public static HashMap<String, String> NewExpenseWhoEnteredInputBox() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "inputBoxForAddingExpensesWho");
		return map;
	}
	
	public static HashMap<String, String> NewExpensePlannedCheckBox() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "inputBoxForAddingExpensesPlannedChk");
		return map;
	}
	
	public static HashMap<String, String> NewExpenseCommentInputBox() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "inputBoxForAddingExpensesComment");
		return map;
	}
	
	public static HashMap<String, String> NewExpenseAddToDBButton() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "addEntryToExpensesDBButton");
		return map;
	}
	
	public static HashMap<String, String> ExpensesTable() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "table");
		return map;
	}
	
	public static HashMap<String, String> TablePagesLinkNumbers() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "nav");
		return map;
	}
	
	public static HashMap<String, String> DeleteExpenseByIdButton() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "deleteCommentsByIdButton");
		return map;
	}
	
	public static HashMap<String, String> DeleteEntireTableButton() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Id", "deleteEntireTableButton");
		return map;
	}
	
	public static List<String> ListOfPossibleExpenses() {
		return Arrays.asList("Rock", "Paper", "Scissors", "Lizzard", "Spock", "Bubu");
	}
	
}
