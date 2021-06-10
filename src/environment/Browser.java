package environment;

import java.util.concurrent.TimeUnit;

import javax.naming.NamingException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.opera.OperaDriver;


public class Browser {
	
	/**
	 * @param nameOfBrowser can be Chrome, Firefox, Edge, Opera, IE11
	 * @return a WebDriver instance
	 * @throws InterruptedException
	 * @throws NamingException
	 */
	public WebDriver initialize(String nameOfBrowser) throws InterruptedException, NamingException {

		//setting the driver executable
		System.setProperty("webdriver.chrome.driver", ".\\Driver\\chromedriver.exe");
		System.setProperty("webdriver.gecko.driver", ".\\Driver\\geckodriver.exe");
		System.setProperty("webdriver.edge.driver", ".\\Driver\\msedgedriver.exe");
		System.setProperty("webdriver.opera.driver", ".\\Driver\\operadriver.exe");
		System.setProperty("webdriver.ie.driver", ".\\Driver\\IEDriverServer.exe");
		
		// Initialize the proper webdriver element based on what browser was requested
		WebDriver driver;
		switch (nameOfBrowser)
		{
			case "Chrome":
				driver = new ChromeDriver();
			    break;
			case "Firefox":
				driver = new FirefoxDriver();
			    break;
			case "Edge":
				driver = new EdgeDriver();
			    break;
			case "Opera":
				driver = new OperaDriver();
			    break;
			case "IE11":
				driver = new InternetExplorerDriver();
			    break;
			 default:
				throw new NamingException("Bubu happened..."); 
		}
		
		// Remove any preexisting cookies
		driver.manage().deleteAllCookies();
		//Applied wait time
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().timeouts().pageLoadTimeout(30, TimeUnit.SECONDS);
		//maximize window
		driver.manage().window().maximize();
	    
		// Return the needed driver element
		return driver;
	
	}

}
