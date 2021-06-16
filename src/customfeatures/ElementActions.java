package customfeatures;

import javax.naming.NamingException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementActions{

	private WebDriver _ui;

    public ElementActions(WebDriver _ui) throws InterruptedException, NamingException
    {
    	this._ui = _ui;
    }
	
	public void customScrollTo(String id) {
		WebElement ele = _ui.findElement(By.id(id));
		((JavascriptExecutor) _ui).executeScript("arguments[0].scrollIntoView({ behavior: 'auto', block: 'center', inline: 'center' });", ele);
	}
	
	public void customScrollTo(WebElement ele) {
		((JavascriptExecutor) _ui).executeScript("arguments[0].scrollIntoView({ behavior: 'auto', block: 'center', inline: 'center' });", ele);
	}
	
	public void highlight(WebElement ele, boolean add) {
		if (add == true) {
			((JavascriptExecutor) _ui).executeScript("arguments[0].style.outline = '#f00 solid 2px';", ele);
		} else {
			((JavascriptExecutor) _ui).executeScript("arguments[0].style.outline = 'none';", ele);
		}
	}
	
	public void removeFocusFromACertainElement(WebElement ele) {
		((JavascriptExecutor) _ui).executeScript("arguments[0].blur();", ele);
	}

	public void customClick(String id) {
		WebElement ele = _ui.findElement(By.id(id));
		customScrollTo(ele); // Scroll to the element first
		ele.click(); // Simply click on the element
	}
	
	public void customClick(WebElement ele) {
		highlight(ele, true);
		customScrollTo(ele); // Scroll to the element first
		ele.click(); // Then simply click
		highlight(ele, false);
	}
	
}
