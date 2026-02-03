package sampletest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Handlingdropdown extends Base {
	public void dropdown()
	{
		driver.navigate().to("https://selenium.qabible.in/select-input.php");
		WebElement dropdown = driver.findElement(By.xpath("//select[@id='single-input-field']"));
		Select select = new Select(dropdown);
		select.selectByContainsVisibleText("Yellow");
		//select.selectByValue("Red");
		//select.selectByIndex(3);
	}

	public static void main(String[] args) {
		Handlingdropdown handlingdropdown = new Handlingdropdown();
		handlingdropdown.browserInitialization();
		handlingdropdown.dropdown();
		
	}

}
