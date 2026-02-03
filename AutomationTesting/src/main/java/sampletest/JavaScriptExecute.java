package sampletest;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class JavaScriptExecute extends Base {
	public void javascript()
	{
		driver.navigate().to("https://www.amazon.in/");
		JavascriptExecutor executor = (JavascriptExecutor) driver; //intializing the driver in executer - interface
		executor.executeScript("window.scrollBy(0,1000)");
		executor.executeScript("window.scrollBy(0,-500)");
		WebElement element = driver.findElement(By.id("nav_cs_sell_T3"));
		//executor.executeScript("arguments[0].click();",element); // to click 
		element.click();
	}

	public static void main(String[] args) {
		JavaScriptExecute scriptexecute = new JavaScriptExecute();
		scriptexecute.browserInitialization();
		scriptexecute.javascript();
	}

}
