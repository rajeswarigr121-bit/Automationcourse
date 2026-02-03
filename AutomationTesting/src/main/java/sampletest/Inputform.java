package sampletest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Inputform extends Base {
	public void enterMessage()
	{
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		WebElement message = driver.findElement(By.id("single-input-field"));
		System.out.println(message.isEnabled());
		message.sendKeys("Hello");
		WebElement showmessage = driver.findElement(By.id("button-one"));
		showmessage.click();
	}

	public static void main(String[] args) 
	{
		Inputform inputform = new Inputform();
		inputform.browserInitialization();
		inputform.enterMessage();

	}

}
