package sampletest;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindowHandling {
	WebDriver driver;
	public void verifyMultipleWindow()
	{
		driver = new ChromeDriver();
		driver.get("https://webdriveruniversity.com/");
		driver.manage().window().maximize();
		
		WebElement contactus = driver.findElement(By.xpath("//h1[text()='CONTACT US']"));
		contactus.click();
		WebElement loginportal = driver.findElement(By.xpath("//h1[text()='LOGIN PORTAL']"));
		loginportal.click();
		String parentwindow = driver.getWindowHandle(); //to get the unique id of the window
		System.out.println(parentwindow);
		Set<String> childwindows = driver.getWindowHandles(); //to get the unique id of multiple window
		String title = ""; 
		for(String childWindowsUniqueId:childwindows)
		if(!childWindowsUniqueId.equals(parentwindow)) //to exclude parent window id in last step
		{
			System.out.println(childWindowsUniqueId);
			driver.switchTo().window(childWindowsUniqueId);
			//System.out.println(driver.getTitle());
			title = driver.getTitle();
			
		}
		if(title.equals("WebDriver | Login Portal"))
		{
			WebElement username = driver.findElement(By.xpath("//input[@id='text']"));
			username.sendKeys("RajeswariGR");
			WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
			password.sendKeys("Rajeswari@123");
		}
		if(title.equals("WebDriver | Contact Us"))
		{
		 WebElement firstname = driver.findElement(By.xpath("//input[@name='first_name']"));
		 firstname.sendKeys("Rajeswari");
		 WebElement email = driver.findElement(By.xpath("//input[@name='email']"));
		 email.sendKeys("rajeswarigr121@gmail.com");
		}
		
	}

	public static void main(String[] args) {
		MultipleWindowHandling windowhandling = new MultipleWindowHandling();
	    windowhandling.verifyMultipleWindow();

	}

}
