package sampletest;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {
	WebDriver driver; //driver global declaration
	
	public void fileupload() //we use sendkeys()
	{
		driver = new ChromeDriver(); //driver initialization
		driver.get("https://the-internet.herokuapp.com/upload");
		driver.manage().window().maximize();
		WebElement file = driver.findElement(By.id("file-upload"));
		file.sendKeys("C:\\Users\\Girija\\Downloads\\RAJESWARI Resume-1_251117_092211 (3).pdf");
		WebElement upload = driver.findElement(By.id("file-submit"));
		upload.click();
	}
	
	public void filesuploadsnew() throws AWTException //we use robotclass()
	{
		driver.navigate().to("https://www.ilovepdf.com/pdf_to_word");
		WebElement pdffiles = driver.findElement(By.id("pickfiles"));
		pdffiles.click();
		StringSelection selection = new StringSelection("C:\\Users\\Girija\\Downloads\\RAJESWARI Resume.pdf"); //StringSelection is the class user when we use robot class
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null); //We use this step to copy the path in clipboard Toolkit is class //getDefaultToolkit().getSystemClipboard().setContents() - all these are methods used in Tookit
		Robot robot = new Robot();//new Robot()-imports with throws declaration -AWTException
		robot.delay(2000);
		robot.keyPress(KeyEvent.VK_CONTROL); // KeyEvent is class, VK - Virtual keys
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL); //release
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyPress(KeyEvent.VK_ENTER);
		
	} 

	public static void main(String[] args) throws AWTException 
	{
		FileUpload upload = new FileUpload();
		upload.fileupload();
		upload.filesuploadsnew();

	}

}
