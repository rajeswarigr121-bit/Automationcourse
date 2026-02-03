package sampletest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Alert extends Base {
	public void alertaction()
	{
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement alert = driver.findElement(By.xpath("//button[@class='btn btn-success']"));
		alert.click();
		driver.switchTo().alert().accept();
	}
	public void alertaction2()
	{
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement alert2 = driver.findElement(By.xpath("//button[@class='btn btn-warning']"));
		alert2.click();
		driver.switchTo().alert().accept();
		driver.switchTo().alert().dismiss();
	}
	public void enterMessageAlert()
	{
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
	    WebElement alert3 = driver.findElement(By.xpath("//button[@class='btn btn-danger']"));
	    alert3.click();
	    driver.switchTo().alert().sendKeys("Hello Kitty");
	    driver.switchTo().alert().accept();
	}

	public static void main(String[] args) {
		Alert alert = new Alert();
		alert.browserInitialization();
		//alert.alertaction();
		//alert.alertaction2();
		alert.enterMessageAlert();

	}

}
