package customfeatures;

import javax.naming.NamingException;

import org.openqa.selenium.WebDriver;

public class PromptActions {

	private WebDriver _ui;

    public PromptActions(WebDriver _ui) throws InterruptedException, NamingException
    {
    	this._ui = _ui;
    }
	
	public void acceptPrompt() {
		// Switch to the prompt message and accept it
		_ui.switchTo().alert().accept();
	}
	
	public void cancelPrompt() {
		// Switch to the prompt message and cancel it
		_ui.switchTo().alert().dismiss();
	}
	
	public String getTextFromPrompt() {
		// Switch to the prompt message and return the text from it
		return _ui.switchTo().alert().getText();
	}
	
}
