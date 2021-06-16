package customfeatures;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import static org.openqa.selenium.support.ui.ExpectedConditions.presenceOfElementLocated;

import javax.naming.NamingException;

public class Pause {

	private WebDriver _ui;

    public Pause(WebDriver _ui) throws InterruptedException, NamingException
    {
    	this._ui = _ui;
    }
	
	public void untilElementPresent (String elementId) {

		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(_ui);
        try {
    		wait.until(presenceOfElementLocated(By.id(elementId)));
        }
        catch (Exception e) {
        	Assertions.fail(e.getStackTrace().toString());
        }
	}
	
	public void untilElementPresent (WebElement element) {

		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(_ui);
        try {
    		wait.until(presenceOfElementLocated(By.id(element.getAttribute("Id"))));
        }
        catch (Exception e) {
        	Assertions.fail(e.getStackTrace().toString());
        }
	}
	
	public void whileElementPresent (String elementId) {

		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(_ui);
        try {
    		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id(elementId)));
        }
        catch (Exception e) {
        	
        }
	}
}
