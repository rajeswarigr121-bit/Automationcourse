package sampletest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Locators extends Base {
	public void idlocator()
	{
		WebElement showmessage = driver.findElement(By.id("single-input-field"));
		///WebElement showmessage1 = driver.findElement(By.id("value-a"));
	}
	public void classlocator()
	{
		WebElement showmessage = driver.findElement(By.className("form-control"));
	}
	public void namelocator()
	{
		WebElement showmessage = driver.findElement(By.name(""));
	}
	public void linkedtext()
	{
		WebElement simpleformdemo = driver.findElement(By.linkText("Simple Form Demo"));
	}
	public void partiallinktext()
	{
		WebElement simpleformdemo = driver.findElement(By.partialLinkText("Simple form"));
	}
	public void cssselector()
	{
		WebElement showmessage = driver.findElement(By.cssSelector("input#single-input-field"));//tag and id
		WebElement showmessage1 = driver.findElement(By.cssSelector("input[placeholder=Message]")); //tag and attribute
		WebElement showmessage2 = driver.findElement(By.cssSelector("input.form-control[placeholder=Message]")); //tag,class and attribute
		WebElement showmessage3 = driver.findElement(By.cssSelector("input.form-control")); // tag and class
	}
	public void absoluteXpath()
	{
		WebElement showmessage = driver.findElement(By.xpath("/html/body/section/div/div/div[2]/div[1]/div/div[2]/form/div[1]/input"));
		WebElement showmessage1 = driver.findElement(By.xpath("//input[@id='single-input-field']"));
	}
	public void dynamicXpath()
	{
		WebElement showmessage = driver.findElement(By.xpath("//input[contains(@id,'single-input-field')]"));
		WebElement showmessage1 = driver.findElement(By.xpath("//button[text()='Show Message']"));
		WebElement showmessage2 = driver.findElement(By.xpath("//input[starts-with(@id,'single-input-field')]"));
		WebElement showmessage3 = driver.findElement(By.xpath("//input[@id='single-input-field' or @placeholder='Message']"));
		WebElement showmessage4 = driver.findElement(By.xpath("//input[@id='single-input-field' and @placeholder='Message']"));
		
	}
	public void accessmethod()
	{
		WebElement child = driver.findElement(By.xpath("//a[@class='navbar-brand']//child::img[@alt='logo']"));
		WebElement parent = driver.findElement(By.xpath("//button[@id='button-one']//parent::form"));
		WebElement following = driver.findElement(By.xpath("//button[@id='button-one']//following::div[@id='message-one']"));
		WebElement preceding = driver.findElement(By.xpath("//button[@id='button-one']//preceding::label[@for='inputEmail4']"));
		WebElement ancestor = driver.findElement(By.xpath("//button[@id='button-one']//ancestor::div[@class='row']"));
		WebElement descendant = driver.findElement(By.xpath("//form[@method='POST']//descendant::button[@id='button-one']"));
		WebElement showmessage5 = driver.findElement(By.xpath("(//input[@type='text'])[1]"));
	}
	public static void main(String[] args) {

	}

}
