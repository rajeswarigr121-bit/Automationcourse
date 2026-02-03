package sampletest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Base {
	WebDriver driver; // to use in multiple methods
	
	public void browserInitialization()
	{
	 driver = new ChromeDriver(); //import WebDriver and ChromeDriver
		//WebDriver driver = new EdgeDriver();
		//WebDriver driver = new FirefoxDriver();
		driver.get("https://selenium.qabible.in/index.php");// getmethod is used to pass the url
		driver.manage().window().maximize(); // manage().window().maximize() - all are methods (stndrd form of code)
	}
	public void closeAndQuit()
	{ 
		driver.close(); //to close that particular window
		//driver.quit(); //to close multiple windows.
	}
    
	public static void main(String[] args) {
		
		Base base = new Base();
		base.browserInitialization();
		base.closeAndQuit();
		
	}

}
