package sampletest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CheckboxAndRadioButton extends Base {
	public void checkbox()
	{
		driver.navigate().to("https://selenium.qabible.in/check-box-demo.php");
		WebElement checkbox = driver.findElement(By.xpath("//input[@id='gridCheck']"));
		checkbox.click();
		System.out.println(checkbox.isSelected()); // isSelected - to check whether the field is selected or not
		
	}
	public void radiobutton()
	{
		driver.navigate().to("https://selenium.qabible.in/radio-button-demo.php");
		WebElement radiobutton = driver.findElement(By.xpath("//input[@id='inlineRadio1']"));
		radiobutton.click();
	}
	public void multiplecheckbox()
	{
		driver.navigate().to("https://selenium.qabible.in/check-box-demo.php");
		List<WebElement> multiplecheckbox = driver.findElements(By.xpath("//input[@class='check-box-list']")); // here we use findElements bcoz we need select multiple fields.
		for(WebElement findelements:multiplecheckbox) 
		{
			findelements.click();
		}
	}

	public static void main(String[] args) {
		CheckboxAndRadioButton checkboxandaadiobutton = new CheckboxAndRadioButton();
		checkboxandaadiobutton.browserInitialization();
		checkboxandaadiobutton.checkbox();
		//checkboxandaadiobutton.radiobutton();
		//checkboxandaadiobutton.multiplecheckbox();
	}
                                        
}
