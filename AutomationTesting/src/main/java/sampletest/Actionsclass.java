package sampletest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class Actionsclass extends Base {
	public void dragaction()
	{
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement dragvalues = driver.findElement(By.xpath("//span[text()='Draggable n°1']")); // we use dynamic xpath (text()) bcoz there is no other attribute type. 
		Actions action = new Actions(driver); //import 1stActions.
		action.moveToElement(dragvalues).click();
		action.doubleClick(dragvalues).perform();
		WebElement dropbox = driver.findElement(By.xpath("//div[@id='mydropzone']"));
		action.dragAndDrop(dragvalues, dropbox).build().perform();
		
	}

	public static void main(String[] args) {
		Actionsclass actionsclass = new Actionsclass();
		actionsclass.browserInitialization();
		actionsclass.dragaction();

	}

}
